package com.transit_trouble.models.vehicles;

import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.screens.game.Asset;

import java.util.Collections;
import java.util.List;

/**
 * Abstract base class gathering the common properties and behaviors of road vehicles.
 */
public abstract class Vehicle {

    /** Unique identifier for saving and loading the game state (persistence). */
    private String id;

    /** * The maximum design speed of the vehicle.
     * Renamed from 'speed' to 'baseSpeed' to support variable current speeds.
     */
    protected float baseSpeed;

    /** * The actual, current movement speed of the vehicle.
     * This can dynamically change (e.g., slowing down behind another vehicle).
     */
    protected float currentSpeed;

    /** The maximum transport capacity of the vehicle. */
    protected int capacity;

    /** The regular maintenance cost of the vehicle. */
    protected int maintenanceCost;

    /** The age of the vehicle, affecting maintenance frequency. */
    protected int age;

    /** The current amount of cargo or passengers on the vehicle. */
    protected int currentLoad;

    /** The specific type of cargo this vehicle can transport. */
    protected CargoType cargoType;

    /** The list of stops (coordinates) the vehicle repeatedly follows. */
    protected List<Coordinate> route;

    /** * A list of specific coordinates where the vehicle is strictly required to stop,
     * load/unload, and wait. Differentiates actual stops from standard path tiles.
     */
    protected List<Coordinate> targetStops;

    /** The index of the current coordinate in the route list. */
    protected int actTile;

    /** Tracks the movement progress between the current tile and the next one (0.0 to 1.0). */
    protected float progress;

    /** Flag to track if the vehicle is currently waiting due to an obstacle or missing road. */
    protected boolean waiting = false;

    private boolean passedTrafficLight = false;

    /**
     * Constructs a new {@code Vehicle} with the specified identifier.
     *
     * @param id The unique identifier for this vehicle.
     */
    public Vehicle(String id) {
        this.id = id;
        this.currentLoad = 0;
        this.actTile = 0;
        this.age = 0;
        this.progress = 0f;
    }

    /**
     * Moves the vehicle along its route based on the elapsed time.
     * It uses the vehicle's CURRENT speed and deltaTime to progress towards the next coordinate.
     * Note: The route reversal logic has been moved to VehicleManager to support complex stops.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void move(float deltaTime) {
        // If there is no route, or we are waiting, there is nowhere to move
        if (route == null || route.isEmpty() || waiting) {
            return;
        }

        // Calculate the distance moved in this frame using currentSpeed
        float distanceToMove = currentSpeed * deltaTime;

        // Add to progress (assuming the distance between two adjacent tiles is 1 unit)
        progress += distanceToMove;

        // Cap the progress safely. The actual jump to the next tile is handled
        // by the proceedToNextTile() method after validation in VehicleManager.
        if (progress >= 1.0f) {
            progress = 1.0f;
        }
    }

    /**
     * Reverses the route when the vehicle reaches the last tile.
     * This allows the vehicle to travel back and forth between the stops endlessly.
     * Called exclusively by the VehicleManager when the end of the line is reached.
     */
    public void reverseRoute() {
        if (route != null && !route.isEmpty()) {
            Collections.reverse(route);
            actTile = 0; // Reset index to the new start
            progress = 0f; // Reset progress to start moving immediately
        }
    }

    /**
     * Finalizes the move to the next tile and resets progress.
     * Should be called by the Manager after successful path validation.
     */
    public void proceedToNextTile() {
        if (route != null && actTile < route.size() - 1) {
            actTile++;
            progress = 0f;
            setWaiting(false);
            passedTrafficLight = false;
        }
    }

    /**
     * Looks ahead and returns the coordinate of the tile the vehicle intends to enter.
     *
     * @return The next Coordinate in the route, or null if at the end/invalid.
     */
    public Coordinate peekNextTile() {
        if (route != null && actTile < route.size() - 1) {
            return route.get(actTile + 1);
        }
        return null;
    }

    /**
     * Sets the waiting state of the vehicle. Used for traffic lights, missing roads, and loading times.
     *
     * @param waiting {@code true} if the vehicle should pause its movement, {@code false} to resume.
     */
    public void setWaiting(boolean waiting) {
        this.waiting = waiting;
    }

    /**
     * Checks if the vehicle is currently in a waiting state.
     *
     * @return {@code true} if waiting, {@code false} if moving.
     */
    public boolean isWaiting() {
        return waiting;
    }

    /**
     * Retrieves the current amount of cargo or passengers loaded on the vehicle.
     *
     * @return The current load amount.
     */
    public int getCurrentLoad() {
        return this.currentLoad;
    }

    /**
     * Retrieves the maximum cargo or passenger capacity of the vehicle.
     *
     * @return The maximum capacity limit.
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * Gets the base (maximum) speed of this vehicle.
     * @return The base speed as a float.
     */
    public float getBaseSpeed() {
        return this.baseSpeed;
    }

    /**
     * Gets the current, actual movement speed of the vehicle.
     * @return The current speed as a float.
     */
    public float getCurrentSpeed() {
        return this.currentSpeed;
    }

    /**
     * Sets the current movement speed of the vehicle.
     * Used by the VehicleManager to slow down vehicles in traffic.
     * @param newSpeed The new speed to set.
     */
    public void setCurrentSpeed(float newSpeed) {
        this.currentSpeed = newSpeed;
    }

    public boolean hasPassedTrafficLight() {
        return passedTrafficLight;
    }

    public void setPassedTrafficLight(boolean value) {
        this.passedTrafficLight = value;
    }

    /**
     * Resets the vehicle's current speed back to its maximum base speed.
     * Should be called when the road ahead is clear.
     */
    public void resetSpeed() {
        this.currentSpeed = this.baseSpeed;
    }

    /**
     * Loads the specified amount of cargo or passengers at the stop.
     * It checks if the vehicle has enough remaining capacity for the new amount.
     *
     * @param amount The amount to load.
     * @return {@code true} if the loading was successful, {@code false} if there is not enough capacity.
     */
    public boolean load(int amount) {
        if (amount < 0) {
            return false;
        }

        // Check if the cargo fits within the maximum capacity
        if (this.currentLoad + amount <= this.capacity) {
            this.currentLoad += amount;
            return true;
        }

        // Return false if the full amount does not fit
        return false;
    }

    /**
     * Unloads all transported cargo at the destination and returns its amount.
     * Resets the current load of the vehicle to zero.
     *
     * @return The amount of cargo or passengers successfully unloaded.
     */
    public int unload() {
        int unloadedAmount = this.currentLoad;
        this.currentLoad = 0; // The vehicle becomes empty
        return unloadedAmount;
    }

    public String getId() {
        return this.id;
    }

    public CargoType getCargoType() {
        return this.cargoType;
    }

    public List<Coordinate> getRoute() {
        return this.route;
    }

    public List<Coordinate> getTargetStops() {
        return this.targetStops;
    }

    public int getActTile() {
        return this.actTile;
    }

    public void setRoute(List<Coordinate> coords) {
        this.route = coords;
    }

    public void setTargetStops(List<Coordinate> targetStops) {
        this.targetStops = targetStops;
    }

    public void setCargoType(CargoType type) {
        this.cargoType = type;
    }

    public float getProgress() {
        return this.progress;
    }

    /**
     * Calculates the cardinal direction the vehicle needs to move to reach the next tile.
     *
     * @param nextTile The target coordinate.
     * @return The required {@link Direction}, or null if invalid.
     */
    public Direction getMoveDirection(Coordinate nextTile) {
        if (nextTile == null || route == null || route.isEmpty()) return null;

        Coordinate current = route.get(actTile);

        int dx = nextTile.getX() - current.getX();
        int dy = nextTile.getY() - current.getY();

        if (dx == 1 && dy == 0) return Direction.EAST;
        if (dx == -1 && dy == 0) return Direction.WEST;
        if (dx == 0 && dy == 1) return Direction.NORTH;
        if (dx == 0 && dy == -1) return Direction.SOUTH;

        return null;
    }

    public abstract Asset getAsset();
}