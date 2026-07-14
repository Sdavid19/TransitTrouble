package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.RoadObjectType;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.utils.Layers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoadObjectItemTest {

    @Test
    void constructor_shouldSetTrafficLightLayer() {
        RoadObjectItem item = new RoadObjectItem(
                100, "TrafficLight", ItemType.ROAD_OBJECT,
                RoadObjectType.TRAFFIC_LIGHT, 1
        );

        assertEquals(Layers.ROAD_OBJECT, item.getLayer());
    }

    @Test
    void constructor_shouldSetStopLayer() {
        RoadObjectItem item = new RoadObjectItem(
                100, "Stop", ItemType.ROAD_OBJECT,
                RoadObjectType.STOP, 1
        );

        assertEquals(Layers.ROAD, item.getLayer());
    }

    @Test
    void getPlacementDirection_shouldAlwaysReturnWest() {
        RoadObjectItem item = new RoadObjectItem(
                100, "Stop", ItemType.ROAD_OBJECT,
                RoadObjectType.STOP, 1
        );

        assertEquals(Direction.WEST, item.getPlacementDirection());
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenNotGrassTile() {
        RoadObjectItem item = new RoadObjectItem(
                100, "Stop", ItemType.ROAD_OBJECT,
                RoadObjectType.STOP, 1
        );

        Tile tile = mock(Tile.class);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenTrafficLightWithoutRoad() {
        RoadObjectItem item = new RoadObjectItem(
                100, "TL", ItemType.ROAD_OBJECT,
                RoadObjectType.TRAFFIC_LIGHT, 1
        );

        GrassTile tile = mock(GrassTile.class);

        when(tile.getRoadTile()).thenReturn(null);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenRoadOutCountLessThan3() {
        RoadObjectItem item = new RoadObjectItem(
                100, "TL", ItemType.ROAD_OBJECT,
                RoadObjectType.TRAFFIC_LIGHT, 1
        );

        GrassTile tile = mock(GrassTile.class);
        RoadTile road = mock(RoadTile.class);

        when(tile.getRoadTile()).thenReturn(road);
        when(road.getOutCount()).thenReturn(2);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnTrue_whenTrafficLightValid() {
        RoadObjectItem item = new RoadObjectItem(
                100, "TL", ItemType.ROAD_OBJECT,
                RoadObjectType.TRAFFIC_LIGHT, 1
        );

        GrassTile tile = mock(GrassTile.class);
        RoadTile road = mock(RoadTile.class);

        when(tile.getRoadTile()).thenReturn(road);
        when(road.getOutCount()).thenReturn(3);

        assertTrue(item.canBePlacedOn(tile));
    }

    @Test
    void place_shouldCallPlaceTrafficLight() {
        RoadObjectItem item = new RoadObjectItem(
                100, "TL", ItemType.ROAD_OBJECT,
                RoadObjectType.TRAFFIC_LIGHT, 1
        );

        RoadManager rm = mock(RoadManager.class);
        Tile tile = mock(Tile.class);

        when(rm.placeTrafficLight(tile.getCoordinate())).thenReturn(true);

        boolean result = item.place(tile, Direction.WEST, rm);

        assertTrue(result);
        verify(rm).placeTrafficLight(tile.getCoordinate());
    }

    @Test
    void place_shouldCallPlaceStop() {
        RoadObjectItem item = new RoadObjectItem(
                100, "Stop", ItemType.ROAD_OBJECT,
                RoadObjectType.STOP, 1
        );

        RoadManager rm = mock(RoadManager.class);
        Tile tile = mock(Tile.class);

        when(rm.placeStop(tile)).thenReturn(true);

        boolean result = item.place(tile, Direction.WEST, rm);

        assertTrue(result);
        verify(rm).placeStop(tile);
    }
}