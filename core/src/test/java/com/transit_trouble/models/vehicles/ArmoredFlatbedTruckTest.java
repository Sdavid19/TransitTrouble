package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArmoredFlatbedTruckTest {

    @Test
    void properties_areCorrect() {
        ArmoredFlatbedTruck t = new ArmoredFlatbedTruck("x");

        assertEquals(CargoType.STEEL, t.getCargoType());
        assertEquals(1.5f, t.getBaseSpeed());
        assertEquals(70, t.getCapacity());
        assertEquals(Asset.ARMORED_FLATBED_TRUCK, t.getAsset());
    }
}