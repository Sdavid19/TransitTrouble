package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeavyDumpTruckTest {

    @Test
    void constructor_setsAllPropertiesCorrectly() {
        HeavyDumpTruck truck = new HeavyDumpTruck("t1");

        assertEquals(CargoType.IRON_ORE, truck.getCargoType());
        assertEquals(1.4f, truck.getBaseSpeed());
        assertEquals(80, truck.getCapacity());
        assertEquals("t1", truck.getId());
    }

    @Test
    void getAsset_returnsCorrectAsset() {
        HeavyDumpTruck truck = new HeavyDumpTruck("t1");

        assertEquals(Asset.HEAVY_DUMP_TRUCK, truck.getAsset());
    }
}