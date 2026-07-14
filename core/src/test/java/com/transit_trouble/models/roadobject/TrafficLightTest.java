package com.transit_trouble.models.roadobject;

import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;

import static org.junit.jupiter.api.Assertions.*;

class TrafficLightTest {

    private EnumMap<Direction, Float> createMap(Direction... dirs) {
        EnumMap<Direction, Float> map = new EnumMap<>(Direction.class);
        for (Direction d : dirs) {
            map.put(d, 1f);
        }
        return map;
    }

    @Test
    void initialUpdate_shouldSelectFirstAvailableDirection() {
        TrafficLight light = new TrafficLight();

        EnumMap<Direction, Float> map = createMap(Direction.NORTH, Direction.EAST);
        light.setGreenLightDuration(map);

        light.update(0);

        assertNotNull(light.getCurrentGreenDirection());
        assertTrue(map.containsKey(light.getCurrentGreenDirection()));
    }

    @Test
    void canGo_shouldBeTrueOnlyForCurrentDirection() {
        TrafficLight light = new TrafficLight();

        EnumMap<Direction, Float> map = createMap(Direction.NORTH, Direction.SOUTH);
        light.setGreenLightDuration(map);

        light.update(0);

        Direction current = light.getCurrentGreenDirection();

        assertTrue(light.canGo(current));

        for (Direction d : map.keySet()) {
            if (d != current) {
                assertFalse(light.canGo(d));
            }
        }
    }

    @Test
    void update_shouldSwitchDirection_afterDuration() {
        TrafficLight light = new TrafficLight();

        EnumMap<Direction, Float> map = createMap(Direction.NORTH, Direction.EAST);
        light.setGreenLightDuration(map);

        light.update(0);
        Direction first = light.getCurrentGreenDirection();

        light.update(1.1f); // duration = 1f → váltania kell

        Direction second = light.getCurrentGreenDirection();

        assertNotEquals(first, second);
        assertTrue(map.containsKey(second));
    }

    @Test
    void switchShouldCycleThroughDirections() {
        TrafficLight light = new TrafficLight();

        EnumMap<Direction, Float> map = createMap(Direction.NORTH, Direction.EAST);
        light.setGreenLightDuration(map);

        light.update(0);
        Direction first = light.getCurrentGreenDirection();

        light.update(1.1f);
        Direction second = light.getCurrentGreenDirection();

        light.update(1.1f);
        Direction third = light.getCurrentGreenDirection();

        assertEquals(first, third);
    }

    @Test
    void addDuration_shouldAddNewDirection() {
        TrafficLight light = new TrafficLight();

        light.addDuration(Direction.NORTH, 2f);

        EnumMap<Direction, Float> map = new EnumMap<>(Direction.class);
        map.put(Direction.NORTH, 2f);

        light.setGreenLightDuration(map);

        light.update(0);

        assertEquals(Direction.NORTH, light.getCurrentGreenDirection());
    }
}