package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A lower capacity truck for transporting wood.
 */
public class LightLogTruck extends CargoTruck {

    /**
     * Creates the light log truck.
     *
     * @param id The unique identifier for this truck.
     */
    public LightLogTruck(String id) {
        super(id);
        this.cargoType = CargoType.PAPER;
        this.baseSpeed = 2.2f;
        this.capacity = 30;
    }

    @Override
    public Asset getAsset() {
        return Asset.LIGHT_LOG_TRUCK;
    }
}
