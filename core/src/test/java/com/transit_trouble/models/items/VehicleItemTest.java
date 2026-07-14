package com.transit_trouble.models.items;

import static org.junit.jupiter.api.Assertions.*;

import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.VehicleType;
import org.junit.jupiter.api.Test;


class VehicleItemTest {

    @Test
    void constructor_shouldSetAllFieldsCorrectly() {
        VehicleType vehicleType = VehicleType.CITYBUS;
        CargoType cargoType = CargoType.PASSENGERS;

        VehicleItem item = new VehicleItem(
                1000,
                "City Bus",
                vehicleType,
                cargoType,
                42
        );

        assertEquals(1000, item.getPrice());
        assertEquals("City Bus", item.getName());
        assertEquals(vehicleType, item.getVehicleType());
        assertEquals(cargoType, item.getCargoType());
        assertEquals(42, item.getIconId());
    }

    @Test
    void getters_shouldReturnCorrectValues() {
        VehicleItem item = new VehicleItem(
                500,
                "Cargo Truck",
                VehicleType.ARMORED_FLATBED_TRUCK,
                CargoType.COPPER,
                7
        );

        assertEquals(500, item.getPrice());
        assertEquals("Cargo Truck", item.getName());
        assertEquals(VehicleType.ARMORED_FLATBED_TRUCK, item.getVehicleType());
        assertEquals(CargoType.COPPER, item.getCargoType());
        assertEquals(7, item.getIconId());
    }
}