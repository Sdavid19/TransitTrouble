package com.transit_trouble.controllers;

import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.items.BridgeItem;
import com.transit_trouble.models.items.Item;
import com.transit_trouble.models.items.RoadItem;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.vehicles.Vehicle;
import com.transit_trouble.models.utils.Direction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameStateTest {

    GameState state;

    @BeforeEach
    void setUp() {
        state = new GameState();
    }

    @Test
    void setAndGetSelectedItem() {
        Item item = mock(Item.class);

        state.setSelectedItem(item);

        assertEquals(item, state.getSelectedItem());
    }

    @Test
    void emptySelectedItem_setsNull() {
        state.setSelectedItem(mock(Item.class));

        state.emptySelectedItem();

        assertNull(state.getSelectedItem());
    }

    @Test
    void setAndGetSelectedVehicle() {
        Vehicle v = mock(Vehicle.class);

        state.setSelectedVehicle(v);

        assertEquals(v, state.getSelectedVehicle());
    }

    @Test
    void setAndGetSelectedFacility() {
        Facility f = mock(Facility.class);

        state.setSelectedFacility(f);

        assertEquals(f, state.getSelectedFacility());
    }

    @Test
    void addToRoute_andClearRoute() {
        Stop stop = mock(Stop.class);

        state.addToCurrentRoute(stop);

        assertEquals(1, state.getCurrentRoute().size());

        state.clearCurrentRoute();

        assertTrue(state.getCurrentRoute().isEmpty());
    }

    @Test
    void setDefiningRoute() {
        state.setDefiningRoute(true);

        assertTrue(state.isDefiningRoute());
    }

    @Test
    void changeDirection_noItem_doesNothing() {
        state.changeActiveRoadItemDirection(true);
        // no exception = success
    }

    @Test
    void changeDirection_roadItem_clockwise() {
        RoadItem roadItem = mock(RoadItem.class);
        Direction dir = mock(Direction.class);
        Direction rotated = mock(Direction.class);

        when(roadItem.getDir()).thenReturn(dir);
        when(dir.rotateClockwise()).thenReturn(rotated);

        state.setSelectedItem(roadItem);

        state.changeActiveRoadItemDirection(true);

        verify(roadItem).setDir(rotated);
    }

    @Test
    void changeDirection_roadItem_counterClockwise() {
        RoadItem roadItem = mock(RoadItem.class);
        Direction dir = mock(Direction.class);
        Direction rotated = mock(Direction.class);

        when(roadItem.getDir()).thenReturn(dir);
        when(dir.rotateCounterClockwise()).thenReturn(rotated);

        state.setSelectedItem(roadItem);

        state.changeActiveRoadItemDirection(false);

        verify(roadItem).setDir(rotated);
    }

    @Test
    void changeDirection_bridgeItem_clockwise() {
        BridgeItem bridgeItem = mock(BridgeItem.class);
        Direction dir = mock(Direction.class);
        Direction rotated = mock(Direction.class);

        when(bridgeItem.getDir()).thenReturn(dir);
        when(dir.rotateClockwise()).thenReturn(rotated);

        state.setSelectedItem(bridgeItem);

        state.changeActiveRoadItemDirection(true);

        verify(bridgeItem).setDir(rotated);
    }

    @Test
    void changeDirection_bridgeItem_counterClockwise() {
        BridgeItem bridgeItem = mock(BridgeItem.class);
        Direction dir = mock(Direction.class);
        Direction rotated = mock(Direction.class);

        when(bridgeItem.getDir()).thenReturn(dir);
        when(dir.rotateCounterClockwise()).thenReturn(rotated);

        state.setSelectedItem(bridgeItem);

        state.changeActiveRoadItemDirection(false);

        verify(bridgeItem).setDir(rotated);
    }
}