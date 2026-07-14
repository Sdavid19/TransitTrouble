package com.transit_trouble.models.tiles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ForestTileTest {

    @Test
    void constructor_shouldSetInitialTreeCount() {
        ForestTile tile = new ForestTile(0, 0, 2);

        assertEquals(2, tile.getTreeCount());
    }

    @Test
    void growTrees_shouldNotGrow_ifBelowInterval() {
        ForestTile tile = new ForestTile(0, 0, 0);

        int result = tile.growTrees(0.1f);

        assertEquals(0, result);
        assertEquals(0, tile.getTreeCount());
    }

    @Test
    void growTrees_shouldIncreaseTreeCount_whenIntervalPassed() {
        ForestTile tile = new ForestTile(0, 0, 0);

        // brute-force: nagyon nagy deltaTime -> biztosan triggerel
        int result = tile.growTrees(999999f);

        assertEquals(1, result);
        assertEquals(1, tile.getTreeCount());
    }

    @Test
    void growTrees_shouldStopAtMaxTrees() {
        ForestTile tile = new ForestTile(0, 0, 3);

        // 1 növekedés -> 4 (max)
        tile.growTrees(999999f);
        assertEquals(4, tile.getTreeCount());

        // már nem nő tovább
        int result = tile.growTrees(999999f);
        assertEquals(0, result);
        assertEquals(4, tile.getTreeCount());
    }

    @Test
    void justReachedMax_shouldReturnTrueOnceOnly() {
        ForestTile tile = new ForestTile(0, 0, 3);

        tile.growTrees(999999f); // eléri a maxot

        assertTrue(tile.justReachedMax());

        // másodszor már false
        assertFalse(tile.justReachedMax());
    }

    @Test
    void justReachedMax_shouldReturnFalse_ifNotMaxed() {
        ForestTile tile = new ForestTile(0, 0, 1);

        tile.growTrees(0.1f);

        assertFalse(tile.justReachedMax());
    }
}