package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MinibusTest {

    @Test
    void constructor_setsAllFieldsCorrectly() {
        Minibus bus = new Minibus("b1");

        assertAll(
                () -> assertEquals("b1", bus.getId()),
                () -> assertEquals(2.6f, bus.getBaseSpeed()),
                () -> assertEquals(20, bus.getCapacity()),
                () -> assertEquals(CargoType.PASSENGERS, bus.getCargoType()),
                () -> assertEquals(Asset.MINI_BUS, bus.getAsset())
        );
    }

    @Test
    void getAsset_returnsMiniBusAsset() {
        Minibus bus = new Minibus("b1");
        assertEquals(Asset.MINI_BUS, bus.getAsset());
    }

    @Test
    void multipleInstances_areIndependent() {
        Minibus bus1 = new Minibus("a1");
        Minibus bus2 = new Minibus("b2");

        assertEquals("a1", bus1.getId());
        assertEquals("b2", bus2.getId());
        assertEquals(20, bus1.getCapacity());
        assertEquals(20, bus2.getCapacity());
    }

    @Test
    void inheritsFromBusAndVehicle() {
        Minibus bus = new Minibus("b1");

        assertTrue(bus instanceof Bus);
        assertTrue(bus instanceof Vehicle);
    }

    @Test
    void valuesAreImmutableAfterConstruction() {
        Minibus bus = new Minibus("b1");

        assertEquals(2.6f, bus.getBaseSpeed());
        assertEquals(20, bus.getCapacity());
        assertEquals("b1", bus.getId());
    }
}