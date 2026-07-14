package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FullIntersectionRoadTileTest {

    @Test
    void constructor_setsAllDirectionsTrue() {
        FullIntersectionRoadTile tile = new FullIntersectionRoadTile(5, 10);

        assertTrue(tile.canGo(Direction.NORTH));
        assertTrue(tile.canGo(Direction.SOUTH));
        assertTrue(tile.canGo(Direction.EAST));
        assertTrue(tile.canGo(Direction.WEST));
    }

    @Test
    void constructor_setsCorrectCoordinates() {
        FullIntersectionRoadTile tile = new FullIntersectionRoadTile(3, 7);

        assertEquals(3, tile.getCoordinate().x);
        assertEquals(7, tile.getCoordinate().y);
    }

    @Test
    void outCount_shouldBeFour() {
        FullIntersectionRoadTile tile = new FullIntersectionRoadTile(0, 0);

        assertEquals(4, tile.getOutCount());
    }

    @Test
    void isIntersection_behavior() {
        FullIntersectionRoadTile tile = new FullIntersectionRoadTile(0, 0);

        // intersection tile-nek minősül
        assertTrue(tile.getOutCount() >= 3);
    }
}