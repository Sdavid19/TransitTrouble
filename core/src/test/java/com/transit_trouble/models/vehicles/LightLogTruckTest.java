package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LightLogTruckTest {

    @Test
    void constructor_setsAllPropertiesCorrectly() {
        LightLogTruck truck = new LightLogTruck("t1");

        assertEquals(CargoType.PAPER, truck.getCargoType());
        assertEquals(2.2f, truck.getBaseSpeed());
        assertEquals(30, truck.getCapacity());
        assertEquals("t1", truck.getId());
    }

    @Test
    void getAsset_returnsCorrectAsset() {
        LightLogTruck truck = new LightLogTruck("t1");

        assertEquals(Asset.LIGHT_LOG_TRUCK, truck.getAsset());
    }
}