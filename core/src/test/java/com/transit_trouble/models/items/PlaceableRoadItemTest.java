package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlaceableRoadItemTest {

    private static class TestItem extends PlaceableRoadItem {

        public TestItem(int price, String name, ItemType type, int tileId) {
            super(price, name, type, tileId);
        }

        @Override
        public int getLayer() {
            return 10;
        }

        @Override
        public Direction getPlacementDirection() {
            return Direction.NORTH;
        }

        @Override
        public boolean place(Tile tile, Direction dir, RoadManager rm) {
            return true;
        }

        @Override
        public boolean canBePlacedOn(Tile tile) {
            return false;
        }
    }

    @Test
    void constructor_shouldStoreTileId() {
        TestItem item = new TestItem(100, "Test", ItemType.BRIDGE, 42);

        assertEquals(42, item.getTileId());
    }

    @Test
    void inheritance_shouldWorkCorrectly() {
        TestItem item = new TestItem(50, "Item", ItemType.DELETE, 7);

        assertEquals(7, item.getTileId());
        assertEquals(10, item.getLayer());
        assertEquals(Direction.NORTH, item.getPlacementDirection());
    }

    @Test
    void abstractMethods_shouldBeCallable() {
        TestItem item = new TestItem(50, "Item", ItemType.DELETE, 1);

        Tile tile = mock(Tile.class);
        RoadManager rm = mock(RoadManager.class);

        assertTrue(item.place(tile, Direction.EAST, rm));
        assertFalse(item.canBePlacedOn(tile));
    }
}