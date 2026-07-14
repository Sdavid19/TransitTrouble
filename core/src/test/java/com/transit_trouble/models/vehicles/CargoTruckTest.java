package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CargoTruckTest {

    static class TestCargoTruck extends CargoTruck {
        public TestCargoTruck(String id) {
            super(id);
        }

        @Override
        public Asset getAsset() {
            return Asset.BASIC_DUMP_TRUCK;
        }
    }

    @Test
    void constructor_initializesWithoutError() {
        CargoTruck truck = new TestCargoTruck("truck");
        assertNotNull(truck);
    }
}