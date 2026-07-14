package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StandardFlatbedTruckTest {

    @Test
    void constructor_initializesAllFieldsCorrectly() {
        StandardFlatbedTruck truck = new StandardFlatbedTruck("t1");

        assertAll(
                () -> assertEquals("t1", truck.getId()),
                () -> assertEquals(CargoType.COAL, truck.getCargoType()),
                () -> assertEquals(2.0f, truck.getBaseSpeed()),
                () -> assertEquals(40, truck.getCapacity()),
                () -> assertEquals(Asset.STANDARD_FLATBED_TRUCK, truck.getAsset())
        );
    }

    @Test
    void getAsset_returnsCorrectAsset() {
        StandardFlatbedTruck truck = new StandardFlatbedTruck("t1");

        assertEquals(Asset.STANDARD_FLATBED_TRUCK, truck.getAsset());
    }

    @Test
    void multipleInstances_areIndependent() {
        StandardFlatbedTruck t1 = new StandardFlatbedTruck("a");
        StandardFlatbedTruck t2 = new StandardFlatbedTruck("b");

        assertEquals("a", t1.getId());
        assertEquals("b", t2.getId());
        assertEquals(40, t1.getCapacity());
        assertEquals(40, t2.getCapacity());
        assertEquals(CargoType.COAL, t1.getCargoType());
        assertEquals(CargoType.COAL, t2.getCargoType());
    }

    @Test
    void inheritsFromCargoTruckAndVehicle() {
        StandardFlatbedTruck truck = new StandardFlatbedTruck("t1");

        assertTrue(truck instanceof CargoTruck);
        assertTrue(truck instanceof Vehicle);
    }

    @Test
    void valuesRemainConsistentAfterConstruction() {
        StandardFlatbedTruck truck = new StandardFlatbedTruck("t1");

        assertEquals(2.0f, truck.getBaseSpeed());
        assertEquals(40, truck.getCapacity());
        assertEquals(CargoType.COAL, truck.getCargoType());
        assertEquals("t1", truck.getId());
    }
}