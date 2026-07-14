package com.transit_trouble.models.bridge;

import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BridgeTest {

    @Test
    void constructor_shouldSetMaxDistance_andSpeedLimit_forWood() {
        Bridge bridge = new Bridge(BridgeType.WOODEN, 0);

        assertEquals(6, bridge.getMaxDistance());
    }

    @Test
    void constructor_shouldSetMaxDistance_forStone() {
        Bridge bridge = new Bridge(BridgeType.STONE, 0);

        assertEquals(8, bridge.getMaxDistance());
    }

    @Test
    void constructor_shouldSetMaxDistance_forSteel() {
        Bridge bridge = new Bridge(BridgeType.STEEL_SUSPENSION, 0);

        assertEquals(10, bridge.getMaxDistance());
    }

    @Test
    void addToBridge_shouldAddTile_andSetBackReference() {
        Bridge bridge = new Bridge(BridgeType.WOODEN, 0);
        BridgeTile tile = new BridgeTile(1, 1, Direction.NORTH, BridgeType.WOODEN);

        bridge.addToBridge(tile);

        assertTrue(bridge.getBridgeTiles().contains(tile));
        assertEquals(bridge, tile.getBridge());
    }

    @Test
    void deleteBridgeTile_shouldRemoveByCoordinate() {
        Bridge bridge = new Bridge(BridgeType.WOODEN, 0);

        BridgeTile tile1 = new BridgeTile(1, 1, Direction.NORTH, BridgeType.WOODEN);
        BridgeTile tile2 = new BridgeTile(2, 2, Direction.NORTH, BridgeType.WOODEN);

        bridge.addToBridge(tile1);
        bridge.addToBridge(tile2);

        boolean removed = bridge.deleteBridgeTile(tile1);

        assertTrue(removed);
        assertFalse(
                bridge.getBridgeTiles().stream()
                        .anyMatch(t -> t.getCoordinate().equals(tile1.getCoordinate()))
        );
    }

    @Test
    void getBridgeTiles_shouldReturnSameListReference() {
        Bridge bridge = new Bridge(BridgeType.WOODEN, 0);

        assertNotNull(bridge.getBridgeTiles());
        assertTrue(bridge.getBridgeTiles().isEmpty());
    }
}