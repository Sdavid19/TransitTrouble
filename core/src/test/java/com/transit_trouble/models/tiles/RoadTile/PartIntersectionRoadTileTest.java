package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PartIntersectionRoadTileTest {

    @Test
    void north_shouldAllowNorthWestEast() {
        PartIntersectionRoadTile tile = new PartIntersectionRoadTile(0, 0, Direction.NORTH);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.WEST));
        assertTrue(tile.canGo(Direction.EAST));

        assertFalse(tile.canGo(Direction.SOUTH));
    }

    @Test
    void east_shouldAllowEastNorthSouth() {
        PartIntersectionRoadTile tile = new PartIntersectionRoadTile(0, 0, Direction.EAST);

        assertTrue(tile.canGo(Direction.EAST));
        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.SOUTH));

        assertFalse(tile.canGo(Direction.WEST));
    }

    @Test
    void south_shouldAllowSouthEastWest() {
        PartIntersectionRoadTile tile = new PartIntersectionRoadTile(0, 0, Direction.SOUTH);

        assertTrue(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.EAST));
        assertTrue(tile.canGo(Direction.WEST));

        assertFalse(tile.canGo(Direction.NORTH));
    }

    @Test
    void west_shouldAllowWestSouthNorth() {
        PartIntersectionRoadTile tile = new PartIntersectionRoadTile(0, 0, Direction.WEST);

        assertTrue(tile.canGo(Direction.WEST));
        assertTrue(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.NORTH));

        assertFalse(tile.canGo(Direction.EAST));
    }
}