package com.transit_trouble.models.tiles.BaseTiles;

import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WaterTileTest {

    @Test
    void newTile_shouldHaveNoBridge() {
        WaterTile tile = new WaterTile(2, 3);

        assertNull(tile.getBridgeTile());
    }

    @Test
    void addBridge_shouldSetBridgeTile() {
        WaterTile tile = new WaterTile(0, 0);
        BridgeTile bridge1 = new BridgeTile(0, 0, Direction.WEST, BridgeType.WOODEN);

        tile.addBridge(bridge1);

        assertEquals(bridge1, tile.getBridgeTile());
    }

    @Test
    void removeBridge_shouldClearBridgeTile() {
        WaterTile tile = new WaterTile(0, 0);
        BridgeTile bridge = new BridgeTile(1, 1, Direction.WEST, BridgeType.WOODEN);

        tile.addBridge(bridge);
        assertNotNull(tile.getBridgeTile());

        tile.removeBridge();

        assertNull(tile.getBridgeTile());
    }

    @Test
    void addBridge_shouldOverrideExistingBridge() {
        WaterTile tile = new WaterTile(0, 0);
        BridgeTile bridge1 = new BridgeTile(1, 1, Direction.WEST, BridgeType.WOODEN);
        BridgeTile bridge2 = new BridgeTile(2, 2, Direction.WEST, BridgeType.STEEL_SUSPENSION);

        tile.addBridge(bridge1);
        tile.addBridge(bridge2);

        assertEquals(bridge2, tile.getBridgeTile());
    }
}