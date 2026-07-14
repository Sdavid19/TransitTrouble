package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A larger capacity, slower, but more expensive to maintain city bus.
 */
public class CityBus extends Bus {

    /**
     * Instantiates the city bus and sets its movement speed.
     *
     * @param id The unique identifier for this city bus.
     */
    public CityBus(String id) {
        super(id);

        /** * Set the specific movement speed and capacity for this vehicle type.
         * A speed of 2.0f means it moves across 2 tiles per second (at 1.0x game speed).
         */
        this.baseSpeed = 2.0f;
        this.capacity = 40;
    }


    @Override
    public Asset getAsset() {
        return Asset.CITY_BUS;
    }
}