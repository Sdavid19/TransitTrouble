package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A more secure transporter for high-value finished products.
 */
public class ArmoredFlatbedTruck extends CargoTruck {

    /**
     * Creates the special armored truck.
     *
     * @param id The unique identifier for this truck.
     */
    public ArmoredFlatbedTruck(String id) {
        super(id);
        this.cargoType = CargoType.STEEL;
        this.baseSpeed = 1.5f;
        this.capacity = 70;
    }


    @Override
    public Asset getAsset() {
        return Asset.ARMORED_FLATBED_TRUCK;
    }
}
