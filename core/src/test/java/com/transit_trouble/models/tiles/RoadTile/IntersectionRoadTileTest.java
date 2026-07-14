package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.roadobject.TrafficLight;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class IntersectionRoadTileTest {

    @Test
    void constructor_initialState_nullTrafficLight() {
        IntersectionRoadTile tile = new IntersectionRoadTile(1, 2);

        assertNull(tile.getTrafficLight());
    }

    @Test
    void setTrafficLight_setsCorrectly() {
        IntersectionRoadTile tile = new IntersectionRoadTile(0, 0);
        TrafficLight light = mock(TrafficLight.class);

        tile.setTrafficLight(light);

        assertEquals(light, tile.getTrafficLight());
    }

    @Test
    void setTrafficLight_overwriteExisting() {
        IntersectionRoadTile tile = new IntersectionRoadTile(0, 0);
        TrafficLight light1 = mock(TrafficLight.class);
        TrafficLight light2 = mock(TrafficLight.class);

        tile.setTrafficLight(light1);
        tile.setTrafficLight(light2);

        assertEquals(light2, tile.getTrafficLight());
    }

    @Test
    void removeTrafficLight_setsNull() {
        IntersectionRoadTile tile = new IntersectionRoadTile(0, 0);
        TrafficLight light = mock(TrafficLight.class);

        tile.setTrafficLight(light);
        tile.removeTrafficLight();

        assertNull(tile.getTrafficLight());
    }

    @Test
    void removeTrafficLight_whenAlreadyNull_staysNull() {
        IntersectionRoadTile tile = new IntersectionRoadTile(0, 0);

        tile.removeTrafficLight();

        assertNull(tile.getTrafficLight());
    }

    @Test
    void coordinates_areStoredCorrectly() {
        IntersectionRoadTile tile = new IntersectionRoadTile(5, 9);

        assertEquals(5, tile.getCoordinate().x);
        assertEquals(9, tile.getCoordinate().y);
    }
}