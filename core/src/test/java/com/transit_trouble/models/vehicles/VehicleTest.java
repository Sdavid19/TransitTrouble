package com.transit_trouble.models.vehicles;

import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    static class TestVehicle extends Vehicle {
        public TestVehicle(String id) {
            super(id);
            this.baseSpeed = 1f;
            this.currentSpeed = 1f;
            this.capacity = 10;
        }

        @Override
        public Asset getAsset() {
            return Asset.MINI_BUS;
        }
    }

    @Test
    void constructor_shouldInitializeState() {
        TestVehicle v = new TestVehicle("V1");

        assertAll(
                () -> assertEquals("V1", v.getId()),
                () -> assertEquals(0, v.getCurrentLoad()),
                () -> assertEquals(0, v.getActTile()),
                () -> assertEquals(0f, v.getProgress()),
                () -> assertFalse(v.isWaiting())
        );
    }

    @Test
    void load_shouldAcceptValidAmount() {
        TestVehicle v = new TestVehicle("V1");
        assertTrue(v.load(5));
        assertEquals(5, v.getCurrentLoad());
    }

    @Test
    void load_shouldRejectNegative() {
        TestVehicle v = new TestVehicle("V1");
        assertFalse(v.load(-1));
    }

    @Test
    void load_shouldRejectOverCapacity() {
        TestVehicle v = new TestVehicle("V1");
        assertFalse(v.load(999));
    }

    @Test
    void unload_shouldResetLoad() {
        TestVehicle v = new TestVehicle("V1");
        v.load(5);

        assertEquals(5, v.unload());
        assertEquals(0, v.getCurrentLoad());
    }

    @Test
    void route_shouldBeSetAndRetrieved() {
        TestVehicle v = new TestVehicle("V1");

        List<Coordinate> route = List.of(
                new Coordinate(0, 0),
                new Coordinate(1, 0)
        );

        v.setRoute(route);

        assertEquals(route, v.getRoute());
    }

    @Test
    void peekNextTile_shouldReturnNextCoordinate() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(
                new Coordinate(0, 0),
                new Coordinate(1, 0),
                new Coordinate(2, 0)
        ));

        assertEquals(new Coordinate(1, 0), v.peekNextTile());
    }

    @Test
    void peekNextTile_shouldReturnNullAtEnd() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(new Coordinate(0, 0)));

        assertNull(v.peekNextTile());
    }

    @Test
    void move_shouldNotMove_whenWaiting() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(new Coordinate(0, 0), new Coordinate(1, 0)));
        v.setWaiting(true);

        float before = v.getProgress();
        v.move(1f);

        assertEquals(before, v.getProgress());
    }

    @Test
    void move_shouldNotMove_whenRouteInvalid() {
        TestVehicle v = new TestVehicle("V1");

        v.move(1f);

        assertEquals(0f, v.getProgress());
    }

    @Test
    void move_shouldIncreaseProgress() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(new Coordinate(0, 0), new Coordinate(1, 0)));
        v.resetSpeed();

        v.move(1f);

        assertTrue(v.getProgress() > 0);
    }

    @Test
    void proceedToNextTile_shouldAdvance() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(
                new Coordinate(0, 0),
                new Coordinate(1, 0),
                new Coordinate(2, 0)
        ));

        v.proceedToNextTile();

        assertEquals(1, v.getActTile());
        assertEquals(0f, v.getProgress());
        assertFalse(v.isWaiting());
    }

    @Test
    void speed_shouldResetCorrectly() {
        TestVehicle v = new TestVehicle("V1");

        v.setCurrentSpeed(0.2f);
        v.resetSpeed();

        assertEquals(1f, v.getCurrentSpeed());
    }

    // -------------------------
    // DIRECTION BRANCHES
    // -------------------------
    @Test
    void getMoveDirection_shouldReturnAllDirections() {
        TestVehicle v = new TestVehicle("V1");

        v.setRoute(List.of(new Coordinate(0, 0)));

        assertAll(
                () -> assertEquals(Direction.EAST,
                        v.getMoveDirection(new Coordinate(1, 0))),
                () -> assertEquals(Direction.WEST,
                        v.getMoveDirection(new Coordinate(-1, 0))),
                () -> assertEquals(Direction.NORTH,
                        v.getMoveDirection(new Coordinate(0, 1))),
                () -> assertEquals(Direction.SOUTH,
                        v.getMoveDirection(new Coordinate(0, -1))),
                () -> assertNull(v.getMoveDirection(new Coordinate(5, 5)))
        );
    }
}