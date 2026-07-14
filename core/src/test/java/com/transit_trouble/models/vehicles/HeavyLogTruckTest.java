package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeavyLogTruckTest {

    @Test
    void constructor_setsAllPropertiesCorrectly() {
        HeavyLogTruck truck = new HeavyLogTruck("t1");

        assertEquals(CargoType.COPPER, truck.getCargoType());
        assertEquals(1.6f, truck.getBaseSpeed());
        assertEquals(60, truck.getCapacity());
        assertEquals("t1", truck.getId());
    }

    @Test
    void getAsset_returnsCorrectAsset() {
        HeavyLogTruck truck = new HeavyLogTruck("t1");

        assertEquals(Asset.HEAVY_LOG_TRUCK, truck.getAsset());
    }
}