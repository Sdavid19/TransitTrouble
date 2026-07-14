package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StraightRoadTileTest {

    @Test
    void north_or_south_shouldAllowVerticalMovement() {
        StraightRoadTile tile = new StraightRoadTile(0, 0, Direction.NORTH);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.SOUTH));

        assertFalse(tile.canGo(Direction.EAST));
        assertFalse(tile.canGo(Direction.WEST));
    }

    @Test
    void west_or_east_shouldAllowHorizontalMovement() {
        StraightRoadTile tile = new StraightRoadTile(0, 0, Direction.WEST);

        assertTrue(tile.canGo(Direction.WEST));
        assertTrue(tile.canGo(Direction.EAST));

        assertFalse(tile.canGo(Direction.NORTH));
        assertFalse(tile.canGo(Direction.SOUTH));
    }

    @Test
    void south_shouldAlsoBeVertical() {
        StraightRoadTile tile = new StraightRoadTile(0, 0, Direction.SOUTH);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.SOUTH));

        assertFalse(tile.canGo(Direction.EAST));
        assertFalse(tile.canGo(Direction.WEST));
    }

    @Test
    void east_shouldAlsoBeHorizontal() {
        StraightRoadTile tile = new StraightRoadTile(0, 0, Direction.EAST);

        assertTrue(tile.canGo(Direction.WEST));
        assertTrue(tile.canGo(Direction.EAST));

        assertFalse(tile.canGo(Direction.NORTH));
        assertFalse(tile.canGo(Direction.SOUTH));
    }
}