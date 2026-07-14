package com.transit_trouble.models.vehicles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiclesTest {

    @Test
    void allVehicles_shouldHaveValidIds() {

        Vehicle[] vehicles = new Vehicle[] {
                new Minibus("v1"),
                new CityBus("v2"),
                new LightLogTruck("v3"),
                new HeavyLogTruck("v4"),
                new BasicDumpTruck("v5"),
                new HeavyDumpTruck("v6"),
                new StandardFlatbedTruck("v7"),
                new ArmoredFlatbedTruck("v8")
        };

        for (Vehicle v : vehicles) {
            assertAll(
                    () -> assertNotNull(v.getId()),
                    () -> assertFalse(v.getId().isEmpty()),
                    () -> assertTrue(v.getCapacity() > 0)
            );
        }
    }
}