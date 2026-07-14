package com.transit_trouble.models.vehicles;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateTest {

    @Test
    void equals_and_hashCode_workCorrectly() {
        Coordinate a = new Coordinate(1, 2);
        Coordinate b = new Coordinate(1, 2);
        Coordinate c = new Coordinate(2, 3);

        assertTrue(a.equals(b));
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(a, b);

        assertFalse(a.equals(c));
    }

    @Test
    void distanceTo_calculatesCorrectValue() {
        Coordinate a = new Coordinate(0, 0);
        Coordinate b = new Coordinate(3, 4);

        assertEquals(5f, a.distanceTo(b));
    }

    @Test
    void distanceTo_returnsZero_whenNull() {
        Coordinate a = new Coordinate(1, 1);

        assertEquals(0f, a.distanceTo(null));
    }
}