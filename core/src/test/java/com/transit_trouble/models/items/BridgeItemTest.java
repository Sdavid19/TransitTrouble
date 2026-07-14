package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BridgeItemTest {

    @Test
    void constructor_shouldSetDefaultDirectionWest() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        assertEquals(Direction.WEST, item.getDir());
        assertEquals(BridgeType.WOODEN, item.getBridgeType());
    }

    @Test
    void setDir_shouldChangeDirection() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        item.setDir(Direction.NORTH);

        assertEquals(Direction.NORTH, item.getDir());
        assertEquals(Direction.NORTH, item.getPlacementDirection());
    }

    @Test
    void getLayer_shouldReturnRoadLayer() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        assertEquals(com.transit_trouble.models.utils.Layers.ROAD, item.getLayer());
    }

    @Test
    void canBePlacedOn_shouldReturnTrue_whenWaterTileWithoutBridge() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        WaterTile tile = mock(WaterTile.class);
        when(tile.getBridgeTile()).thenReturn(null);

        assertTrue(item.canBePlacedOn(tile));
    }

    @Test
    void canBePlacedOn_shouldReturnFalse_whenNotWaterTile() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        Tile tile = mock(Tile.class);

        assertFalse(item.canBePlacedOn(tile));
    }

    @Test
    void place_shouldCallRoadManager() {
        BridgeItem item = new BridgeItem(100, "Bridge", ItemType.BRIDGE, BridgeType.WOODEN, 1);

        RoadManager rm = mock(RoadManager.class);
        Tile tile = mock(Tile.class);

        when(rm.placeBridge(tile, Direction.WEST, BridgeType.WOODEN)).thenReturn(true);

        boolean result = item.place(tile, Direction.WEST, rm);

        assertTrue(result);
        verify(rm).placeBridge(tile, Direction.WEST, BridgeType.WOODEN);
    }
}