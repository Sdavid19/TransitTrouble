package com.transit_trouble.models.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {

    @Test
    void rotateClockwise_allCases() {
        assertEquals(Direction.EAST, Direction.NORTH.rotateClockwise());
        assertEquals(Direction.SOUTH, Direction.EAST.rotateClockwise());
        assertEquals(Direction.WEST, Direction.SOUTH.rotateClockwise());
        assertEquals(Direction.NORTH, Direction.WEST.rotateClockwise());
    }

    @Test
    void rotateCounterClockwise_allCases() {
        assertEquals(Direction.WEST, Direction.NORTH.rotateCounterClockwise());
        assertEquals(Direction.SOUTH, Direction.WEST.rotateCounterClockwise());
        assertEquals(Direction.EAST, Direction.SOUTH.rotateCounterClockwise());
        assertEquals(Direction.NORTH, Direction.EAST.rotateCounterClockwise());
    }

    @Test
    void directionToDegrees_allCases() {
        assertEquals(270, Direction.directionToDegrees(Direction.NORTH));
        assertEquals(180, Direction.directionToDegrees(Direction.EAST));
        assertEquals(90, Direction.directionToDegrees(Direction.SOUTH));
        assertEquals(0, Direction.directionToDegrees(Direction.WEST));
    }

    @Test
    void toRotation_allCases() {
        assertEquals(3, Direction.toRotation(Direction.NORTH));
        assertEquals(2, Direction.toRotation(Direction.EAST));
        assertEquals(1, Direction.toRotation(Direction.SOUTH));
        assertEquals(0, Direction.toRotation(Direction.WEST));
    }

    @Test
    void isOpposite_trueCases() {
        assertTrue(Direction.NORTH.isOpposite(Direction.SOUTH));
        assertTrue(Direction.SOUTH.isOpposite(Direction.NORTH));
        assertTrue(Direction.EAST.isOpposite(Direction.WEST));
        assertTrue(Direction.WEST.isOpposite(Direction.EAST));
    }

    @Test
    void isOpposite_falseCases() {
        assertFalse(Direction.NORTH.isOpposite(Direction.NORTH));
        assertFalse(Direction.NORTH.isOpposite(Direction.EAST));
        assertFalse(Direction.SOUTH.isOpposite(Direction.EAST));
        assertFalse(Direction.WEST.isOpposite(Direction.SOUTH));
    }

    @Test
    void opposite_allCases() {
        assertEquals(Direction.SOUTH, Direction.NORTH.opposite());
        assertEquals(Direction.NORTH, Direction.SOUTH.opposite());
        assertEquals(Direction.WEST, Direction.EAST.opposite());
        assertEquals(Direction.EAST, Direction.WEST.opposite());
    }

    @Test
    void fullRotationCycle() {
        Direction dir = Direction.NORTH;

        for (int i = 0; i < 4; i++) {
            dir = dir.rotateClockwise();
        }

        assertEquals(Direction.NORTH, dir);
    }

    @Test
    void opposite_nullSafetyNotTriggered() {
        for (Direction d : Direction.values()) {
            assertNotNull(d.opposite());
        }
    }
}