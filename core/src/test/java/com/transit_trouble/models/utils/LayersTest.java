package com.transit_trouble.models.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LayersTest {

    @Test
    void constants_shouldHaveExpectedValues() {
        assertEquals(0, Layers.BASE);
        assertEquals(1, Layers.ROAD);
        assertEquals(2, Layers.ROAD_OBJECT);
        assertEquals(3, Layers.VEHICLES);
    }

    @Test
    void classLoadsWithoutCrash() {
        assertDoesNotThrow(() -> Class.forName(Layers.class.getName()));
    }
}