package com.transit_trouble.managers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameManagerTest {

    @Test
    void constructor_shouldInitializeManagers() {
        GameManager gm = new GameManager();

        assertNotNull(gm.shop);
        assertNotNull(gm.economyManager);
        assertNotNull(gm.player);
        assertNotNull(gm.roadManager);
        assertNotNull(gm.natureManager);
        assertNotNull(gm.facilityManager);
        assertNotNull(gm.vehicleManager);
    }

    @Test
    void setTimeMultiplier_shouldUpdateValue() {
        GameManager gm = new GameManager();

        gm.setTimeMultiplier(2f);

        assertEquals(2f, gm.getTimeMultiplier());
    }

    @Test
    void update_shouldCallManagersWithAdjustedDelta() {
        GameManager gm = new GameManager();

        // mockoljuk a managereket
        gm.vehicleManager = mock(VehicleManager.class);
        gm.facilityManager = mock(FacilityManager.class);
        gm.natureManager = mock(NatureManager.class);
        gm.roadManager = mock(RoadManager.class);

        gm.setTimeMultiplier(2f);

        gm.update(1f); // adjusted = 2f

        verify(gm.vehicleManager).update(2f, gm);
        verify(gm.facilityManager).update(2f);
        verify(gm.natureManager).update(2f);
        verify(gm.roadManager).update(2f);
    }

    @Test
    void update_shouldHandleNullManagersGracefully() {
        GameManager gm = new GameManager();

        gm.vehicleManager = null;
        gm.facilityManager = null;
        gm.natureManager = null;
        gm.roadManager = null;

        assertDoesNotThrow(() -> gm.update(1f));
    }

    @Test
    void defaultMap_shouldBeMAP1() {
        GameManager gm = new GameManager();

        assertEquals(GameManager.MapType.MAP1, gm.selectedMap);
    }
}