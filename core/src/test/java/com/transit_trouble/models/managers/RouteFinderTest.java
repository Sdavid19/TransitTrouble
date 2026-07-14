package com.transit_trouble.models.managers;

import com.transit_trouble.managers.RouteFinder;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RouteFinderTest {

    @Test
    void constructor_shouldCreateInstance() {
        RouteFinder rf = new RouteFinder(List.of(), List.of());
        assertNotNull(rf);
    }

    @Test
    void getRouteThroughStops_nullInput_returnsNull() {
        RouteFinder rf = new RouteFinder(List.of(), List.of());
        assertNull(rf.getRouteThroughStops(null));
    }

    @Test
    void getRouteThroughStops_tooFewStops_returnsNull() {
        RouteFinder rf = new RouteFinder(List.of(), List.of());

        Stop stop = mock(Stop.class);

        assertNull(rf.getRouteThroughStops(List.of(stop)));
    }


    @Test
    void getRouteThroughStops_missingStart_returnsNull() {
        RoadTile tile = mock(RoadTile.class);
        when(tile.getCoordinate()).thenReturn(new Point(1, 0));

        Stop s1 = mock(Stop.class);
        Stop s2 = mock(Stop.class);

        when(s1.getRoadCoordinate()).thenReturn(new Coordinate(0, 0));
        when(s2.getRoadCoordinate()).thenReturn(new Coordinate(1, 0));

        RouteFinder rf = new RouteFinder(List.of(tile), List.of());

        assertNull(rf.getRouteThroughStops(List.of(s1, s2)));
    }
}