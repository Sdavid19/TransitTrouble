package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusTest {

    static class TestBus extends Bus {
        public TestBus(String id) {
            super(id);
        }

        @Override
        public Asset getAsset() {
            return Asset.CITY_BUS;
        }
    }

    @Test
    void constructor_setsPassengerCargoType() {
        Bus bus = new TestBus("test");
        assertEquals(CargoType.PASSENGERS, bus.getCargoType());
    }
}