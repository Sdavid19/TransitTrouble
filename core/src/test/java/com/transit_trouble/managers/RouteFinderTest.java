package com.transit_trouble.managers;

import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RouteFinderTest {

    private List<RoadTile> roads;
    private List<BridgeTile> bridges;
    private RouteFinder rf;

    @BeforeEach
    void setup() {
        roads = new ArrayList<>();
        bridges = new ArrayList<>();
        rf = new RouteFinder(roads, bridges);
    }

    @Test
    void nullStops_returnsNull() {
        assertNull(rf.getRouteThroughStops(null));
    }

    @Test
    void tooFewStops_returnsNull() {
        assertNull(rf.getRouteThroughStops(List.of(
                new Stop("A", new Coordinate(0, 0))
        )));
    }

    @Test
    void missingStartTile_returnsNull() {
        Stop a = new Stop("A", new Coordinate(0, 0));
        Stop b = new Stop("B", new Coordinate(1, 0));

        assertNull(rf.getRouteThroughStops(List.of(a, b)));
    }

    @Test
    void simpleRoute_returnsPath() {
        RoadTile start = new DummyRoad(0, 0);
        RoadTile mid = new DummyRoad(1, 0);
        RoadTile end = new DummyRoad(2, 0);

        roads.add(start);
        roads.add(mid);
        roads.add(end);

        Stop a = new Stop("A", new Coordinate(0, 0));
        Stop b = new Stop("B", new Coordinate(2, 0));

        List<RoadTile> result = rf.getRouteThroughStops(List.of(a, b));

        assertNotNull(result);
        assertTrue(result.size() >= 2);
    }

    @Test
    void routeBetween_sameStartEnd() {
        RoadTile tile = new DummyRoad(0, 0);
        roads.add(tile);

        Stop a = new Stop("A", new Coordinate(0, 0));
        Stop b = new Stop("B", new Coordinate(0, 0));

        List<RoadTile> result = rf.getRouteThroughStops(List.of(a, b));

        assertNotNull(result);
    }

    @Test
    void routeThroughMultipleStops_partialMerge() {
        RoadTile a = new DummyRoad(0, 0);
        RoadTile b = new DummyRoad(1, 0);
        RoadTile c = new DummyRoad(2, 0);

        roads.add(a);
        roads.add(b);
        roads.add(c);

        Stop s1 = new Stop("A", new Coordinate(0, 0));
        Stop s2 = new Stop("B", new Coordinate(1, 0));
        Stop s3 = new Stop("C", new Coordinate(2, 0));

        List<RoadTile> result = rf.getRouteThroughStops(List.of(s1, s2, s3));

        assertNotNull(result);
    }

    static class DummyRoad extends RoadTile {

        private final java.awt.Point p;

        DummyRoad(int x, int y) {
            super(x, y);
            this.p = new java.awt.Point(x, y);
        }

        @Override
        public java.awt.Point getCoordinate() {
            return p;
        }

        @Override
        public boolean canGo(Direction dir) {
            return true;
        }
    }
}