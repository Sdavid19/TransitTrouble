package com.transit_trouble.managers;

import com.transit_trouble.controllers.listeners.VehicleActivityListener;
import com.transit_trouble.models.vehicles.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VehicleManagerTest {

    private VehicleManager vm;
    private GameManager gm;

    @BeforeEach
    void setup() {
        gm = new GameManager();
        vm = new VehicleManager("Test", gm);

        vm.setActivityListener(new VehicleActivityListener() {
            @Override
            public void onCargoUnloaded(int unloaded, CargoType cargoType, int payment) {}

            @Override
            public void onCargoLoaded(int loaded, CargoType cargoType) {}
        });
    }

    private List<Coordinate> route() {
        return List.of(
                new Coordinate(0,0),
                new Coordinate(1,0),
                new Coordinate(2,0)
        );
    }

    @Test
    void addVehicle_allVehicleTypes_branchCoverage() {
        List<Coordinate> r = route();

        assertTrue(vm.addVehicle(0,0, VehicleType.MINIBUS, r, CargoType.PASSENGERS, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.CITYBUS, r, CargoType.PASSENGERS, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.LIGHT_LOG_TRUCK, r, CargoType.PAPER, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.HEAVY_LOG_TRUCK, r, CargoType.WOOD, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.BASIC_DUMP_TRUCK, r, CargoType.COAL, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.HEAVY_DUMP_TRUCK, r, CargoType.COPPER, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.STANDARD_FLATBED_TRUCK, r, CargoType.IRON_ORE, new ArrayList<>()));
        assertTrue(vm.addVehicle(0,0, VehicleType.ARMORED_FLATBED_TRUCK, r, CargoType.STEEL, new ArrayList<>()));

        assertEquals(8, vm.getVehicles().size());
    }

    @Test
    void addVehicle_defaultBranch_returnsFalse() {
        boolean result = vm.addVehicle(0,0, null, route(), CargoType.PASSENGERS, new ArrayList<>());
        assertFalse(result);
    }

    @Test
    void removeVehicle_nullAndMissing() {
        assertFalse(vm.removeVehicle(null));

        Vehicle fake = new Minibus("fake");
        assertFalse(vm.removeVehicle(fake));
    }

    @Test
    void isCoordinateUsed_trueAfterAdd() {
        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        assertTrue(vm.isCoordinateUsed(new Coordinate(0,0)));
    }

    @Test
    void isStopUsed_falseCase() {
        assertFalse(vm.isStopUsed(null));
    }

    @Test
    void update_withLoadingTimer_branch() {
        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        assertDoesNotThrow(() -> vm.update(0.1f, gm));
    }

    @Test
    void update_multipleFrames_execution() {
        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        for (int i = 0; i < 5; i++) {
            assertDoesNotThrow(() -> vm.update(0.16f, gm));
        }
    }

    @Test
    void getVehicles_returnsSameListReference() {
        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        List<Vehicle> v1 = vm.getVehicles();
        List<Vehicle> v2 = vm.getVehicles();

        assertSame(v1, v2);
    }

    @Test
    void addVehicle_invalidInputs_false() {
        assertFalse(vm.addVehicle(0,0,null, route(), CargoType.PASSENGERS, new ArrayList<>()));
        assertFalse(vm.addVehicle(0,0, VehicleType.MINIBUS, null, CargoType.PASSENGERS, new ArrayList<>()));
        assertFalse(vm.addVehicle(0,0, VehicleType.MINIBUS, new ArrayList<>(), CargoType.PASSENGERS, new ArrayList<>()));
    }

    @Test
    void removeVehicle_success() {
        Vehicle v = new Minibus("test");

        List<Coordinate> r = route();
        vm.addVehicle(0,0, VehicleType.MINIBUS, r, CargoType.PASSENGERS, new ArrayList<>());

        Vehicle stored = vm.getVehicles().get(0);

        assertTrue(vm.removeVehicle(stored));
        assertFalse(vm.getVehicles().contains(stored));
    }

    @Test
    void isCoordinateUsed_bothBranches() {
        assertFalse(vm.isCoordinateUsed(null));

        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        assertTrue(vm.isCoordinateUsed(new Coordinate(0,0)));
        assertTrue(vm.isCoordinateUsed(new Coordinate(1,0)));
        assertTrue(vm.isCoordinateUsed(new Coordinate(2,0)));

        assertFalse(vm.isCoordinateUsed(new Coordinate(999,999)));
    }

    @Test
    void getVehicles_isLiveList() {
        List<Vehicle> list = vm.getVehicles();

        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        assertEquals(1, list.size());
    }

    @Test
    void update_emptyVehicles_doesNothing() {
        assertDoesNotThrow(() -> vm.update(0.16f, gm));
    }

    @Test
    void addVehicle_multipleVehicles_allStored() {
        List<Coordinate> r = route();

        vm.addVehicle(0,0, VehicleType.MINIBUS, r, CargoType.PASSENGERS, new ArrayList<>());
        vm.addVehicle(0,0, VehicleType.CITYBUS, r, CargoType.PASSENGERS, new ArrayList<>());
        vm.addVehicle(0,0, VehicleType.HEAVY_LOG_TRUCK, r, CargoType.WOOD, new ArrayList<>());

        assertEquals(3, vm.getVehicles().size());
    }

    @Test
    void addVehicle_unknownType_returnsFalse() {
        boolean result = vm.addVehicle(
                0, 0,
                null,
                route(),
                CargoType.PASSENGERS,
                new ArrayList<>()
        );

        assertFalse(result);
    }

    @Test
    void update_loadingTimer_branch_executes() {
        vm.addVehicle(0,0, VehicleType.MINIBUS, route(), CargoType.PASSENGERS, new ArrayList<>());

        for (int i = 0; i < 30; i++) {
            vm.update(0.1f, gm);
        }

        assertDoesNotThrow(() -> vm.update(0.1f, gm));
    }

    @Test
    void update_vehicleRadar_branch() {
        List<Coordinate> r = route();

        vm.addVehicle(0,0, VehicleType.MINIBUS, r, CargoType.PASSENGERS, new ArrayList<>());
        vm.addVehicle(0,0, VehicleType.MINIBUS, r, CargoType.PASSENGERS, new ArrayList<>());

        for (int i = 0; i < 5; i++) {
            vm.update(0.1f, gm);
        }

        assertEquals(2, vm.getVehicles().size());
    }

    @Test
    void removeVehicle_falseBranch() {
        Vehicle v = new Minibus("x");

        assertFalse(vm.removeVehicle(v));
    }

    @Test
    void addVehicle_allSwitchBranches_hit() {
        List<Coordinate> r = route();

        for (VehicleType type : VehicleType.values()) {
            vm.addVehicle(0,0,type,r,CargoType.PASSENGERS,new ArrayList<>());
        }

        assertTrue(vm.getVehicles().size() > 0);
    }
}