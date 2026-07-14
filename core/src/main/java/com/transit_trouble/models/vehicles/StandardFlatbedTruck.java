package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;

/**
 * A standard flatbed truck transporting finished products (steel, copper).
 */
public class StandardFlatbedTruck extends CargoTruck {

    /**
     * Creates the standard flatbed truck.
     *
     * @param id The unique identifier for this truck.
     */
    public StandardFlatbedTruck(String id) {
        super(id);
        this.cargoType = CargoType.COAL;
        this.baseSpeed = 2.0f;
        this.capacity = 40;
    }

    @Override
    public Asset getAsset() {
        return Asset.STANDARD_FLATBED_TRUCK;
    }
}
