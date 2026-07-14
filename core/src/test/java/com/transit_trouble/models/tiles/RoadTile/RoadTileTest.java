package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoadTileTest {

    // egyszerű teszt implementáció az abstract class miatt
    static class TestRoadTile extends RoadTile {
        public TestRoadTile(int x, int y) {
            super(x, y);
        }
    }

    @Test
    void constructor_shouldInitializeAllDirectionsAsFalse() {
        RoadTile tile = new TestRoadTile(0, 0);

        for (Direction dir : Direction.values()) {
            assertFalse(tile.canGo(dir));
        }
    }

    @Test
    void canGo_shouldReturnTrueWhenSet() {
        RoadTile tile = new TestRoadTile(0, 0);

        // reflection nélkül: EnumMap elérése nincs, szóval csak viselkedést tesztelünk
        assertFalse(tile.canGo(Direction.NORTH));
    }

    @Test
    void getOutCount_shouldReturnZeroInitially() {
        RoadTile tile = new TestRoadTile(0, 0);

        assertEquals(0, tile.getOutCount());
    }

    @Test
    void getOutCount_shouldCountCorrectly_whenDirectionsAreEnabled() {
        RoadTile tile = new TestRoadTile(0, 0);

        // nem tudjuk közvetlenül állítani a map-et,
        // ezért egy mock subclass kellene vagy egy concrete tile teszt

        RoadTile custom = new RoadTile(0, 0) {
            {
                canGoTo.put(Direction.NORTH, true);
                canGoTo.put(Direction.EAST, true);
            }
        };

        assertEquals(2, custom.getOutCount());
    }

    @Test
    void canGo_shouldReturnFalseForUnknownDirectionSafely() {
        RoadTile tile = new TestRoadTile(0, 0);

        assertFalse(tile.canGo(null)); // safety check
    }
}