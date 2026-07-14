package com.transit_trouble.models.tiles;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class TileTest {

    static class TestTile extends Tile {
        public TestTile(int x, int y) {
            super(x, y);
        }
    }

    @Test
    void getCoordinate_shouldReturnCorrectPoint() {
        Tile tile = new TestTile(3, 5);

        assertEquals(new Point(3, 5), tile.getCoordinate());
    }

    @Test
    void equals_shouldReturnTrue_forSameCoordinates() {
        Tile t1 = new TestTile(1, 1);
        Tile t2 = new TestTile(1, 1);

        assertEquals(t1, t2);
    }

    @Test
    void equals_shouldReturnFalse_forDifferentCoordinates() {
        Tile t1 = new TestTile(1, 1);
        Tile t2 = new TestTile(2, 2);

        assertNotEquals(t1, t2);
    }

    @Test
    void equals_shouldReturnFalse_forNull() {
        Tile t1 = new TestTile(1, 1);

        assertNotEquals(t1, null);
    }

    @Test
    void equals_shouldReturnFalse_forDifferentClass() {
        Tile t1 = new TestTile(1, 1);

        Object other = new Object();

        assertNotEquals(t1, other);
    }

    @Test
    void hashCode_shouldBeEqual_forEqualTiles() {
        Tile t1 = new TestTile(7, 8);
        Tile t2 = new TestTile(7, 8);

        assertEquals(t1.hashCode(), t2.hashCode());
    }

    @Test
    void hashCode_shouldDiffer_forDifferentTiles() {
        Tile t1 = new TestTile(7, 8);
        Tile t2 = new TestTile(8, 7);

        assertNotEquals(t1.hashCode(), t2.hashCode());
    }
}