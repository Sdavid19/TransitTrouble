package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BasicDumpTruckTest {

    @Test
    void properties_areCorrect() {
        BasicDumpTruck t = new BasicDumpTruck("x");

        assertEquals(CargoType.WOOD, t.getCargoType());
        assertEquals(1.8f, t.getBaseSpeed());
        assertEquals(50, t.getCapacity());
        assertEquals(Asset.BASIC_DUMP_TRUCK, t.getAsset());
    }
}