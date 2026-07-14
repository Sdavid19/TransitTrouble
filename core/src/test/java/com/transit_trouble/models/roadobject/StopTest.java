package com.transit_trouble.models.roadobject;

import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StopTest {

    @Test
    void constructor_shouldStoreNameAndPosition() {
        Coordinate position = new Coordinate(3, 5);
        Stop stop = new Stop("Central", position);

        assertEquals("Central", stop.getName());
        assertEquals(3, stop.getX());
        assertEquals(5, stop.getY());
    }

    @Test
    void getX_getY_shouldReturnZero_whenPositionIsNull() {
        Stop stop = new Stop("NullStop", null);

        assertEquals(0, stop.getX());
        assertEquals(0, stop.getY());
    }

    @Test
    void getRoadCoordinate_shouldReturnPosition_whenRoadCoordinateNotSet() {
        Coordinate position = new Coordinate(2, 4);
        Stop stop = new Stop("A", position);

        assertEquals(position, stop.getRoadCoordinate());
    }

    @Test
    void getRoadCoordinate_shouldReturnRoadCoordinate_whenSet() {
        Coordinate position = new Coordinate(2, 4);
        Coordinate road = new Coordinate(10, 20);

        Stop stop = new Stop("B", position);
        stop.setRoadCoordinate(road);

        assertEquals(road, stop.getRoadCoordinate());
    }

    @Test
    void setRoadCoordinate_shouldOverrideDefault() {
        Coordinate position = new Coordinate(1, 1);
        Coordinate road = new Coordinate(9, 9);

        Stop stop = new Stop("C", position);
        stop.setRoadCoordinate(road);

        assertEquals(road, stop.getRoadCoordinate());
        assertNotEquals(position, stop.getRoadCoordinate());
    }
}