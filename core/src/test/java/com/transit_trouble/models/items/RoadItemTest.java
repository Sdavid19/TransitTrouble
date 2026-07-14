package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.tiles.RoadTile.RoadType;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoadItemTest {

    @Test
    void constructor_shouldSetDefaultDirectionWest() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        assertEquals(Direction.WEST, item.getDir());
        assertEquals(RoadType.STRAIGHT, item.getRoadType());
    }

    @Test
    void setDir_shouldUpdateDirection() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        item.setDir(Direction.NORTH);

        assertEquals(Direction.NORTH, item.getDir());
        assertEquals(Direction.NORTH, item.getPlacementDirection());
    }

    @Test
    void getLayer_shouldReturnRoadLayer() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        assertEquals(com.transit_trouble.models.utils.Layers.ROAD, item.getLayer());
    }

    @Test
    void canBePlacedOn_shouldReturnTrue_whenValidGrassTile() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        GrassTile tile = mock(GrassTile.class);

        when(tile.getRoadTile()).thenReturn(null);
        when(tile.getFacilityTile()).thenReturn(null);

        assertTrue(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenRoadExists() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        GrassTile tile = mock(GrassTile.class);

        RoadTile road = mock(RoadTile.class);

        when(tile.getRoadTile()).thenReturn(road);
        when(tile.getFacilityTile()).thenReturn(null);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenFacilityExists() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        GrassTile tile = mock(GrassTile.class);

        FacilityTile facility = mock(FacilityTile.class);

        when(tile.getRoadTile()).thenReturn(null);
        when(tile.getFacilityTile()).thenReturn(facility);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void place_shouldCallRoadManager() {
        RoadItem item = new RoadItem(100, "Road", ItemType.ROAD, RoadType.STRAIGHT, 1);

        RoadManager rm = mock(RoadManager.class);
        Tile tile = mock(Tile.class);

        when(rm.placeRoad(tile, Direction.WEST, RoadType.STRAIGHT)).thenReturn(true);

        boolean result = item.place(tile, Direction.WEST, rm);

        assertTrue(result);
        verify(rm).placeRoad(tile, Direction.WEST, RoadType.STRAIGHT);
    }
}