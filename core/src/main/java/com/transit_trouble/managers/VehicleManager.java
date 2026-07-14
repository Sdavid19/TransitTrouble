package com.transit_trouble.managers;

import com.transit_trouble.controllers.listeners.VehicleActivityListener;
import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.facilities.Industry;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.roadobject.TrafficLight;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Manager class responsible for handling and updating all vehicles in the game.
 * It is in a composition relationship with the GameManager and owns the lifecycle of the vehicles.
 */
public class VehicleManager {

    /** The name identifier of the vehicle manager. */
    private String name;

    /** The list of vehicles currently managed and active on the map. */
    private List<Vehicle> vehicles;

    /** Tracks the remaining loading/unloading time (in seconds) for vehicles currently at a target stop. */
    private Map<Vehicle, Float> loadingTimers;

    private GameManager gm;
    private VehicleActivityListener activityListener;

    /**
     * Constructs a new {@code VehicleManager} with the specified name.
     * Initializes the empty list of vehicles and the timer map.
     *
     * @param name The identifier name for this manager.
     */
    public VehicleManager(String name, GameManager manager) {
        this.name = name;
        this.gm = manager;
        this.vehicles = new ArrayList<>();
        this.loadingTimers = new HashMap<>();
    }

    public void setActivityListener(VehicleActivityListener activityListener){
        this.activityListener = activityListener;
    }

    /**
     * Updates the state and position of all managed vehicles.
     * Validates path ahead, checks for traffic collisions (look-ahead radar),
     * and triggers loading/unloading with a 3-second wait at all targeted stops.
     *
     * @param deltaTime The time elapsed since the last frame.
     * @param gm        The GameManager to access road network, facilities, and economy.
     */
    public void update(float deltaTime, GameManager gm) {
        for (Vehicle vehicle : vehicles) {

            // 1. Várakozási idők (megállókban töltött idő) ellenőrzése
            if (loadingTimers.containsKey(vehicle)) {
                float timeLeft = loadingTimers.get(vehicle) - deltaTime;
                if (timeLeft <= 0) {
                    loadingTimers.remove(vehicle);
                    vehicle.setWaiting(false);
                    vehicle.resetSpeed();
                } else {
                    loadingTimers.put(vehicle, timeLeft);
                    continue; // Ebben a frame-ben nem mozog tovább a jármű
                }
            }

            Coordinate nextTile = vehicle.peekNextTile();

            // 2. Útvonal vége ellenőrzés (ha nextTile null, elérte az útvonal végét)
            if (nextTile == null && vehicle.getRoute() != null && !vehicle.getRoute().isEmpty()) {
                vehicle.reverseRoute();
                nextTile = vehicle.peekNextTile();
            }

            if (nextTile != null) {
                // 3. Van-e út?
                boolean roadExists = gm.roadManager.isRoadAt(nextTile);
                if (!roadExists) {
                    vehicle.setWaiting(true);
                    continue;
                }

                // 4. Jelzőlámpa ellenőrzés
                TrafficLight light = gm.roadManager.getTrafficLightAt(nextTile);
                if (light != null) {
                    Direction dir = vehicle.getMoveDirection(nextTile);

                    if (!vehicle.hasPassedTrafficLight()) {
                        Direction incoming = (dir != null) ? dir.opposite() : null;

                        if (incoming == null || !light.canGo(incoming)) {
                            vehicle.setWaiting(true);
                            vehicle.setCurrentSpeed(0);
                            continue;
                        }

                        vehicle.setPassedTrafficLight(true);
                    }
                }

                // --- Collision Avoidance (Radar) ---
                // 5. Look-ahead collision detection
                Vehicle vehicleInFront = getVehicleInFront(vehicle);
                if (vehicleInFront != null) {
                    // Ha az előttünk lévő jármű áll (piros lámpa, dugó, vagy épp rakodik)
                    if (vehicleInFront.isWaiting() || vehicleInFront.getCurrentSpeed() == 0) {
                        if (vehicle.getProgress() > 0.3f) {
                            vehicle.setWaiting(true);
                            vehicle.setCurrentSpeed(0);
                            continue;
                        } else {
                            // Lassítunk, hogy ne menjünk neki hirtelen
                            vehicle.setWaiting(false);
                            vehicle.setCurrentSpeed(vehicle.getBaseSpeed() * 0.5f);
                        }
                    } else {
                        // Ha mozog, de lassabb nálunk, átvesszük a sebességét (konvoj)
                        vehicle.setWaiting(false);
                        vehicle.setCurrentSpeed(Math.min(vehicle.getBaseSpeed(), vehicleInFront.getCurrentSpeed()));
                    }
                } else {
                    vehicle.setWaiting(false);
                    vehicle.resetSpeed();
                }

                Coordinate currentCoord = vehicle.getRoute().get(vehicle.getActTile());
                Tile tile = gm.mapManager.getTile(currentCoord.getX(), currentCoord.getY(), 0);

                if (tile instanceof WaterTile waterTile) {
                    BridgeTile bridgeTile = waterTile.getBridgeTile();

                    if (bridgeTile != null) {
                        float limit = bridgeTile.getBridge().getSpeedLimit();

                        vehicle.setCurrentSpeed(Math.min(vehicle.getCurrentSpeed(), limit));
                    }
                }

                // 6. Mozgás végrehajtása
                vehicle.move(deltaTime);

                // 7. Csempere érkezés és Megálló (target stops) ellenőrzés
                if (vehicle.getProgress() >= 1.0f) {
                    vehicle.proceedToNextTile();
                    // tile váltáskor reseteljük a lámpa állapotot
                    vehicle.setPassedTrafficLight(false);

                    currentCoord = vehicle.getRoute().get(vehicle.getActTile());

                    // Ha a csempe amire most léptünk egy cél-megálló, várakozunk és rakodunk
                    if (vehicle.getTargetStops() != null && vehicle.getTargetStops().contains(currentCoord)) {
                        handleFacilityInteraction(vehicle);
                        loadingTimers.put(vehicle, 3.0f);
                        vehicle.setWaiting(true);
                        if (vehicle.getCurrentSpeed() == 0) {
                            vehicle.resetSpeed();
                        }
                    }
                }
            }
        }
    }

    /**
     * Acts as a short-range radar for a specific vehicle.
     * It checks the tiles immediately ahead of the vehicle to see if another vehicle is occupying them.
     * This prevents overlapping and allows vehicles to adapt their speed.
     *
     * @param subject The vehicle looking ahead.
     * @return The {@link Vehicle} found directly in front, or {@code null} if the road is clear.
     */
    private Vehicle getVehicleInFront(Vehicle subject) {
        List<Coordinate> route = subject.getRoute();
        if (route == null) return null;

        int currentIdx = subject.getActTile();
        int lookAheadDistance = 1;

        for (int i = 1; i <= lookAheadDistance; i++) {
            int checkIdx = currentIdx + i;
            if (checkIdx < route.size()) {
                Coordinate targetCoord = route.get(checkIdx);

                for (Vehicle other : vehicles) {
                    if (other != subject && other.getRoute() != null) {
                        if (other.getActTile() < other.getRoute().size()) {
                            Coordinate otherCoord = other.getRoute().get(other.getActTile());
                            if (targetCoord.equals(otherCoord)) {
                                Direction myDir = subject.getMoveDirection(targetCoord);
                                Direction otherDir = other.getMoveDirection(other.peekNextTile());

                                if (myDir != null && otherDir != null && myDir.isOpposite(otherDir)) {
                                    continue;
                                }
                                return other;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /**
     * Handles the loading and unloading of cargo or passengers when a vehicle reaches a stop.
     * Interacts with the underlying facility (Town or Industry) and updates the player's balance.
     * Search radius has been expanded to a 5x5 grid to be more forgiving with stop placements.
     *
     * @param vehicle The vehicle that has arrived at the stop.
     */
    private void handleFacilityInteraction(Vehicle vehicle) {
        Coordinate currentCoord = vehicle.getRoute().get(vehicle.getActTile());
        Stop stop = gm.roadManager.getStopByRoadCoordinate(currentCoord);
        if (stop == null) return;

        Facility facility = null;

        // Bővített (5x5) keresési terület a megálló körül, hogy megengedőbb legyen a lerakás
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                if (dx == 0 && dy == 0) continue;
                int checkX = stop.getX() + dx;
                int checkY = stop.getY() + dy;

                if (checkX >= 0 && checkX < gm.mapManager.getWidth() &&
                        checkY >= 0 && checkY < gm.mapManager.getHeight()) {

                    Tile tile = gm.mapManager.getTile(checkX, checkY, 0);

                    if (tile instanceof GrassTile grass) {
                        FacilityTile facTile = grass.getFacilityTile();

                        if (facTile != null) {
                            facility = facTile.getFacility();
                            break;
                        }
                    }
                }
            }
            if (facility != null) break;
        }

        if (facility == null) return;

        // --- 1. UNLOAD ---
        if (vehicle.getCurrentLoad() > 0) {
            boolean accepted = false;

            if (facility instanceof Industry ind) {
                accepted = ind.deliverInput(vehicle.getCargoType(), vehicle.getCurrentLoad());
            } else if (facility instanceof Town town) {
                // Towns always accept passengers, but only accept specific cargo
                if (vehicle.getCargoType() == CargoType.PASSENGERS) {
                    accepted = true;
                } else {
                    accepted = town.acceptCargo(vehicle.getCargoType(), vehicle.getCurrentLoad());
                }
            }

            if (accepted) {
                int unloaded = vehicle.unload();
                int payment = unloaded * 10; // Earn $10 per unit delivered
                gm.economyManager.addToBalance(payment);

                this.activityListener.onCargoUnloaded(unloaded, vehicle.getCargoType(), payment);
            }
        }

        // --- 2. LOAD ---
        int spaceLeft = vehicle.getCapacity() - vehicle.getCurrentLoad();
        if (spaceLeft > 0) {
            int loadedAmount = 0;

            if (facility instanceof Industry ind) {
                // Only load if the factory produces what the vehicle can carry
                if (vehicle.getCargoType() == ind.getProduces()) {
                    loadedAmount = ind.takeOutput(spaceLeft);
                }
            } else if (facility instanceof Town town) {
                if (vehicle.getCargoType() == CargoType.PASSENGERS) {
                    loadedAmount = town.takePassengers(spaceLeft);
                }
            }

            if (loadedAmount > 0) {
                vehicle.load(loadedAmount);
                this.activityListener.onCargoLoaded(loadedAmount, vehicle.getCargoType());
            }
        }
    }

    /**
     * Creates a new vehicle, assigns its complete tile-by-tile route, and adds it to the manager.
     * Also triggers the very first loading interaction instantly upon deployment.
     *
     * @param x           The starting X coordinate on the map.
     * @param y           The starting Y coordinate on the map.
     * @param v           The specific type of vehicle to create.
     * @param fullRoute   The complete tile-by-tile coordinate path the vehicle will follow.
     * @param cargo       The type of cargo the vehicle is assigned to transport.
     * @param targetStops The list of specific coordinates where the vehicle should halt for loading/unloading.
     * @return {@code true} if the vehicle was successfully created and added, {@code false} otherwise.
     */
    public boolean addVehicle(int x, int y, VehicleType v, List<Coordinate> fullRoute, CargoType cargo, List<Coordinate> targetStops) {
        if (v == null || fullRoute == null || fullRoute.isEmpty()) {
            return false;
        }

        // Generate a unique identifier for the new vehicle
        String uniqueId = this.name + "_veh_" + UUID.randomUUID().toString().substring(0, 8);
        Vehicle newVehicle = null;

        // Instantiate the correct concrete class based on the requested VehicleType
        switch (v) {
            case MINIBUS: newVehicle = new Minibus(uniqueId); break;
            case CITYBUS: newVehicle = new CityBus(uniqueId); break;
            case LIGHT_LOG_TRUCK: newVehicle = new LightLogTruck(uniqueId); break;
            case HEAVY_LOG_TRUCK: newVehicle = new HeavyLogTruck(uniqueId); break;
            case BASIC_DUMP_TRUCK: newVehicle = new BasicDumpTruck(uniqueId); break;
            case HEAVY_DUMP_TRUCK: newVehicle = new HeavyDumpTruck(uniqueId); break;
            case STANDARD_FLATBED_TRUCK: newVehicle = new StandardFlatbedTruck(uniqueId); break;
            case ARMORED_FLATBED_TRUCK: newVehicle = new ArmoredFlatbedTruck(uniqueId); break;
            default: return false; // Unknown vehicle type
        }

        newVehicle.setRoute(fullRoute);
        newVehicle.setCargoType(cargo);
        newVehicle.setTargetStops(targetStops);
        newVehicle.resetSpeed();

        this.vehicles.add(newVehicle);

        handleFacilityInteraction(newVehicle);
        this.loadingTimers.put(newVehicle, 3.0f);
        newVehicle.setWaiting(true);
        newVehicle.setCurrentSpeed(0);

        return true;
    }

    /**
     * Removes a specific vehicle from the manager and clears its loading timer if it exists.
     *
     * @param v The vehicle to remove.
     * @return {@code true} if the vehicle was successfully found and removed, {@code false} otherwise.
     */
    public boolean removeVehicle(Vehicle v) {
        if (v != null && this.vehicles.contains(v)) {
            this.loadingTimers.remove(v);
            return this.vehicles.remove(v);
        }
        return false;
    }

    /**
     * Returns the list of all currently active vehicles.
     *
     * @return The list of vehicles.
     */
    public List<Vehicle> getVehicles() {
        return this.vehicles;
    }

    public boolean isStopUsed(Stop stop) {
        if (stop == null) return false;
        Coordinate target = stop.getRoadCoordinate();
        for (Vehicle v : vehicles) {
            List<Coordinate> route = v.getRoute();
            if (route != null && route.contains(target)) return true;
        }
        return false;
    }

    public boolean isCoordinateUsed(Coordinate coord) {
        if (coord == null) return false;
        for (Vehicle v : vehicles) {
            List<Coordinate> route = v.getRoute();
            if (route != null && route.contains(coord)) return true;
        }
        return false;
    }
}