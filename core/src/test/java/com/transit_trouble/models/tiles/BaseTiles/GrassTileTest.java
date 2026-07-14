package com.transit_trouble.models.tiles.BaseTiles;

import static org.junit.jupiter.api.Assertions.*;

import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.tiles.ForestTile;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.tiles.RoadTile.StraightRoadTile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

class GrassTileTest {

    @Test
    void newTile_shouldBeEmpty() {
        GrassTile tile = new GrassTile(1, 1);

        assertTrue(tile.isEmpty());
        assertNull(tile.getRoadTile());
        assertNull(tile.getForestTile());
        assertNull(tile.getFacilityTile());
        assertNull(tile.getStop());
    }

    @Test
    void addRoad_shouldSetRoadTile() {
        GrassTile tile = new GrassTile(0, 0);
        RoadTile road = new StraightRoadTile(1, 1, Direction.WEST);

        tile.addRoad(road);

        assertEquals(road, tile.getRoadTile());
        assertFalse(tile.isEmpty());
    }

    @Test
    void addStop_shouldSetStop() {
        GrassTile tile = new GrassTile(0, 0);
        Stop stop = new Stop("Stop", new Coordinate(1, 1));

        tile.addStop(stop);

        assertEquals(stop, tile.getStop());
    }

    @Test
    void growForest_and_cutForest_shouldWork() {
        GrassTile tile = new GrassTile(0, 0);
        ForestTile forest = new ForestTile(0, 0, 1); // ha kell constructor

        tile.growForest(forest);
        assertEquals(forest, tile.getForestTile());

        tile.cutForest();
        assertNull(tile.getForestTile());
    }

    @Test
    void addFacility_and_removeRoad_stop_shouldWork() {
        GrassTile tile = new GrassTile(0, 0);

        FacilityTile facility = new FacilityTile(0, 0);
        RoadTile road = new StraightRoadTile(0, 0, Direction.WEST);
        Stop stop = new Stop("A", new Coordinate(0, 0));

        tile.addFacilityTile(facility);
        tile.addRoad(road);
        tile.addStop(stop);

        assertFalse(tile.isEmpty());

        tile.removeRoad();
        tile.removeStop();

        assertNull(tile.getRoadTile());
        assertNull(tile.getStop());
        assertEquals(facility, tile.getFacilityTile());
    }

    @Test
    void isEmpty_shouldReturnTrueOnlyWhenAllEmpty() {
        GrassTile tile = new GrassTile(0, 0);

        tile.addRoad(new StraightRoadTile(0, 0, Direction.WEST));
        assertFalse(tile.isEmpty());

        tile.removeRoad();
        assertTrue(tile.isEmpty());
    }
}