package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A default dump truck for transporting iron ore and coal.
 */
public class BasicDumpTruck extends CargoTruck {

    /**
     * Creates the basic dump truck.
     *
     * @param id The unique identifier for this truck.
     */
    public BasicDumpTruck(String id) {
        super(id);
        this.cargoType = CargoType.WOOD;
        this.baseSpeed = 1.8f;
        this.capacity = 50;
    }


    @Override
    public Asset getAsset() {
        return Asset.BASIC_DUMP_TRUCK;
    }
}
