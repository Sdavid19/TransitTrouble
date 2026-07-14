package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A larger capacity dump truck for bulk goods.
 */
public class HeavyDumpTruck extends CargoTruck {

    /**
     * Creates the heavy dump truck.
     *
     * @param id The unique identifier for this truck.
     */
    public HeavyDumpTruck(String id) {
        super(id);
        this.cargoType = CargoType.IRON_ORE;
        this.baseSpeed = 1.4f;
        this.capacity = 80;
    }

    @Override
    public Asset getAsset() {
        return Asset.HEAVY_DUMP_TRUCK;
    }
}
