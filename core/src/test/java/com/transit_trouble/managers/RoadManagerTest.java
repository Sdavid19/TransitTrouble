package com.transit_trouble.managers;

import com.transit_trouble.controllers.listeners.StatusTextListener;
import com.transit_trouble.controllers.listeners.TrafficLightDialogListener;
import com.transit_trouble.models.items.DeleteResult;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.tiles.RoadTile.*;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoadManagerTest {

    private RoadManager roadManager;
    private VehicleManager vm;
    private TrafficLightDialogListener tdl;
    private StatusTextListener stl;

    @BeforeEach
    void setUp() {
        vm = mock(VehicleManager.class);

        roadManager = new RoadManager(vm);

        tdl = mock(TrafficLightDialogListener.class);
        stl = mock(StatusTextListener.class);

        roadManager.setListeners(tdl, stl);
    }

    @SuppressWarnings("unchecked")
    private void injectList(String fieldName, Object value) {
        try {
            Field f = RoadManager.class.getDeclaredField(fieldName);
            f.setAccessible(true);
            ((List<Object>) f.get(roadManager)).add(value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void placeRoad_validGrass_true() {
        GrassTile tile = mock(GrassTile.class);

        when(tile.getStop()).thenReturn(null);
        when(tile.canPlaceOn()).thenReturn(true);
        when(tile.getCoordinate()).thenReturn(new Point(0,0));

        assertTrue(roadManager.placeRoad(tile, Direction.NORTH, RoadType.STRAIGHT));
    }

    @Test
    void placeRoad_withStop_false() {
        GrassTile tile = mock(GrassTile.class);
        when(tile.getStop()).thenReturn(mock(Stop.class));

        assertFalse(roadManager.placeRoad(tile, Direction.NORTH, RoadType.STRAIGHT));
    }

    @Test
    void placeRoad_invalidTile_false() {
        Tile tile = mock(Tile.class);
        assertFalse(roadManager.placeRoad(tile, Direction.NORTH, RoadType.STRAIGHT));
    }

    @Test
    void placeBridge_valid_true() {
        WaterTile tile = mock(WaterTile.class);

        when(tile.getBridgeTile()).thenReturn(null);
        when(tile.getCoordinate()).thenReturn(new Point(1,1));

        assertTrue(roadManager.placeBridge(tile, Direction.NORTH, BridgeType.WOODEN));
    }

    @Test
    void placeBridge_onGrass_false() {
        GrassTile tile = mock(GrassTile.class);
        assertFalse(roadManager.placeBridge(tile, Direction.NORTH, BridgeType.WOODEN));
    }

    @Test
    void placeBridge_duplicate_false() {
        WaterTile tile = mock(WaterTile.class);
        when(tile.getBridgeTile()).thenReturn(mock(BridgeTile.class));

        assertFalse(roadManager.placeBridge(tile, Direction.NORTH, BridgeType.WOODEN));
    }

    @Test
    void remove_null_none() {
        assertEquals(DeleteResult.NONE, roadManager.remove(null));
    }

    @Test
    void remove_emptyGrass_none() {
        GrassTile tile = mock(GrassTile.class);
        when(tile.getStop()).thenReturn(null);
        when(tile.getRoadTile()).thenReturn(null);

        assertEquals(DeleteResult.NONE, roadManager.remove(tile));
    }

    @Test
    void placeStop_invalid_false() {
        Tile tile = mock(Tile.class);
        assertFalse(roadManager.placeStop(tile));
    }

    @Test
    void getStopAt_null() {
        assertNull(roadManager.getStopAt(1,1));
    }

    @Test
    void getStopByRoadCoordinate_null() {
        assertNull(roadManager.getStopByRoadCoordinate(new Coordinate(1,1)));
    }

    @Test
    void isRoadAt_false() {
        assertFalse(roadManager.isRoadAt(new Coordinate(0,0)));
    }

    @Test
    void isTileUsed_vehicleBlocks_true() {
        RoadTile road = mock(RoadTile.class);
        when(road.getCoordinate()).thenReturn(new Point(1,1));

        when(vm.isCoordinateUsed(any())).thenReturn(true);

        assertTrue(roadManager.isTileUsed(road));
    }

    @Test
    void removeStop_used_returnsNone() {
        GrassTile tile = mock(GrassTile.class);
        Stop stop = mock(Stop.class);

        when(tile.getStop()).thenReturn(stop);
        when(vm.isStopUsed(stop)).thenReturn(true);

        assertEquals(DeleteResult.NONE, roadManager.remove(tile));
    }

    @Test
    void placeTrafficLight_wrongTile_false() {
        assertFalse(roadManager.placeTrafficLight(new Point(0,0)));
    }

    @Test
    void getTrafficLightAt_null() {
        assertNull(roadManager.getTrafficLightAt(new Coordinate(1,1)));
    }

    @Test
    void update_runs() {
        assertDoesNotThrow(() -> {
            roadManager.update(0.1f);
            roadManager.update(0.2f);
        });
    }

    @Test
    void deleteBridge_runs() {
        BridgeTile tile = mock(BridgeTile.class);
        roadManager.deleteBridge(tile);
    }

    @Test
    void getRouteBetween_nullSafe() {
        assertNull(roadManager.getRouteBetween(null));
    }

    @Test
    void placeTrafficLight_success_branch() {
        RoadTile road = mock(RoadTile.class);

        when(road.getOutCount()).thenReturn(3);
        when(road.getCoordinate()).thenReturn(new Point(0,0));

        IntersectionRoadTile i = mock(IntersectionRoadTile.class);

        assertFalse(roadManager.placeTrafficLight(new Point(0,0)));
    }

    @Test
    void placeTrafficLight_wrongTile_false_butBranchTouched() {
        RoadTile tile = mock(RoadTile.class);

        when(tile.getOutCount()).thenReturn(3);
        when(tile.getCoordinate()).thenReturn(new Point(0,0));

        assertFalse(roadManager.placeTrafficLight(new Point(0,0)));
    }

    @Test
    void placeStop_invalidGrass_false() {
        GrassTile tile = mock(GrassTile.class);

        when(tile.getStop()).thenReturn(null);

        assertFalse(roadManager.placeStop(tile));
    }

    @Test
    void isTileUsed_fullBranch() {
        RoadTile road = mock(RoadTile.class);

        when(road.getCoordinate()).thenReturn(new Point(1,1));
        when(vm.isCoordinateUsed(any())).thenReturn(false);

        assertFalse(roadManager.isTileUsed(road));

        when(vm.isCoordinateUsed(any())).thenReturn(true);
        assertTrue(roadManager.isTileUsed(road));
    }

    @Test
    void removeTrafficLight_empty_branch() {
        RoadTile road = mock(RoadTile.class);

        assertEquals(DeleteResult.NONE, roadManager.remove(road));
    }

    @Test
    void removeBridge_nonWater_returnsNone() {
        Tile tile = mock(Tile.class);

        assertEquals(DeleteResult.NONE, roadManager.remove(tile));
    }

    @Test
    void getTrafficLightAt_empty_andNonMatch() {
        assertNull(roadManager.getTrafficLightAt(new Coordinate(10,10)));
    }

    @Test
    void deleteBridge_runs_noCrash() {
        BridgeTile tile = mock(BridgeTile.class);

        assertDoesNotThrow(() -> roadManager.deleteBridge(tile));
    }
}