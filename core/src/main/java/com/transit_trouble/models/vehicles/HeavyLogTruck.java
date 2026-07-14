package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A larger capacity truck for transporting wood.
 */
public class HeavyLogTruck extends CargoTruck {

    /**
     * Creates the heavy log truck.
     *
     * @param id The unique identifier for this truck.
     */
    public HeavyLogTruck(String id) {
        super(id);
        this.cargoType = CargoType.COPPER;
        this.baseSpeed = 1.6f;
        this.capacity = 60;
    }

    @Override
    public Asset getAsset() {
        return Asset.HEAVY_LOG_TRUCK;
    }
}
