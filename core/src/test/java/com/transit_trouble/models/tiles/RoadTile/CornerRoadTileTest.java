package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CornerRoadTileTest {

    @Test
    void north_shouldAllowNorthAndWest() {
        CornerRoadTile tile = new CornerRoadTile(0, 0, Direction.NORTH);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.WEST));

        assertFalse(tile.canGo(Direction.SOUTH));
        assertFalse(tile.canGo(Direction.EAST));
    }

    @Test
    void south_shouldAllowSouthAndEast() {
        CornerRoadTile tile = new CornerRoadTile(0, 0, Direction.SOUTH);

        assertTrue(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.EAST));

        assertFalse(tile.canGo(Direction.NORTH));
        assertFalse(tile.canGo(Direction.WEST));
    }

    @Test
    void west_shouldAllowSouthAndWest() {
        CornerRoadTile tile = new CornerRoadTile(0, 0, Direction.WEST);

        assertTrue(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.WEST));

        assertFalse(tile.canGo(Direction.NORTH));
        assertFalse(tile.canGo(Direction.EAST));
    }

    @Test
    void east_shouldAllowNorthAndEast() {
        CornerRoadTile tile = new CornerRoadTile(0, 0, Direction.EAST);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.EAST));

        assertFalse(tile.canGo(Direction.SOUTH));
        assertFalse(tile.canGo(Direction.WEST));
    }
}