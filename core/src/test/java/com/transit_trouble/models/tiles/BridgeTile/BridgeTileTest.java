package com.transit_trouble.models.tiles.BridgeTile;

import com.transit_trouble.models.bridge.Bridge;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BridgeTileTest {

    @Test
    void constructor_shouldSetBridgeType() {
        BridgeTile tile = new BridgeTile(0, 0, Direction.NORTH, BridgeType.WOODEN);

        assertEquals(BridgeType.WOODEN, tile.getBridgeType());
    }

    @Test
    void constructor_shouldAllowNorthSouth_whenDirectionIsVertical() {
        BridgeTile tile = new BridgeTile(0, 0, Direction.NORTH, BridgeType.STONE);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.SOUTH));
        assertFalse(tile.canGo(Direction.EAST));
        assertFalse(tile.canGo(Direction.WEST));
    }

    @Test
    void constructor_shouldAllowEastWest_whenDirectionIsHorizontal() {
        BridgeTile tile = new BridgeTile(0, 0, Direction.EAST, BridgeType.STONE);

        assertFalse(tile.canGo(Direction.NORTH));
        assertFalse(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.EAST));
        assertTrue(tile.canGo(Direction.WEST));
    }

    @Test
    void setBridge_shouldStoreBridge() {
        BridgeTile tile = new BridgeTile(0, 0, Direction.NORTH, BridgeType.WOODEN);
        Bridge bridge = new Bridge(BridgeType.WOODEN, 10); // ha kell default ctor

        tile.setBridge(bridge);

        assertEquals(bridge, tile.getBridge());
    }

    @Test
    void bridge_shouldBeNullByDefault() {
        BridgeTile tile = new BridgeTile(0, 0, Direction.NORTH, BridgeType.WOODEN);

        assertNull(tile.getBridge());
    }
}