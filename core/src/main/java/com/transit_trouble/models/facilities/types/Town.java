package com.transit_trouble.models.facilities.types;

import com.badlogic.gdx.Gdx;
import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a town on the map that generates passenger demand and accepts certain goods.
 */
public class Town extends Facility {

    private float passengerDemand;
    private List<CargoType> acceptedGoods;
    private int waitingPassengers;

    public int getWaitingPassengers() {
        return waitingPassengers;
    }

    /** Accumulates passenger fractions until a whole passenger can be generated. */
    private float passengerAccumulator;

    /**
     * Constructs a new {@code Town}.
     *
     * @param id       The unique identifier for the town.
     * @param position The top-left coordinate on the map.
     * @param width    The width of the town in tiles.
     * @param height   The height of the town in tiles.
     */
    public Town(String id, Coordinate position, int width, int height, List<FacilityTile> tiles) {
        super(id, position, width, height, tiles);

        this.acceptedGoods = List.of(CargoType.PASSENGERS, CargoType.STEEL, CargoType.COPPER, CargoType.PAPER, CargoType.COAL);
        this.passengerDemand = 1f;
        this.passengerAccumulator = 0f;
    }

    public float getPassengerDemand() {
        return passengerDemand;
    }

    public List<CargoType> getAcceptedGoods() {
        return List.copyOf(acceptedGoods);
    }

    /**
     * Calculates and returns the number of new passengers waiting to travel.
     *
     * @param deltaTime The time elapsed since the last frame.
     * @return The integer amount of newly generated passengers.
     */
    public int generatePassengers(float deltaTime) {
        // Accumulate fractional passengers over time
        passengerAccumulator += passengerDemand * deltaTime;

        // Extract the whole number of passengers generated
        int generatedPassengers = (int) passengerAccumulator;

        // Keep the remainder for the next frame
        passengerAccumulator -= generatedPassengers;

        if (generatedPassengers > 0) {
            waitingPassengers += generatedPassengers;

            String townName = this.getClass().getSimpleName() + " (" + id + ")";
            Gdx.app.log(
                    "Town",
                    "🏙️ [" + id + "] +" + generatedPassengers +
                            " passengers | waiting: " + waitingPassengers
            );
        }

        return generatedPassengers;
    }



    public int takePassengers(int maxAmount) {

        int taken = Math.min(waitingPassengers, maxAmount);

        waitingPassengers -= taken;

        return taken;
    }

    /**
     * Accepts delivered finished goods if the town has a demand for them.
     *
     * @param cargo  The type of cargo being delivered.
     * @param amount The amount of cargo.
     * @return {@code true} if the town accepted the goods, {@code false} otherwise.
     */
    public boolean acceptCargo(CargoType cargo, int amount) {
        if (acceptedGoods.contains(cargo)) {
            // Processing goods increases town passenger demand slightly as the town grows
            passengerDemand += (amount * 0.01f);
            return true;
        }
        return false;
    }
}
