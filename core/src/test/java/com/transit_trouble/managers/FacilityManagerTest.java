package com.transit_trouble.managers;

import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.facilities.Industry;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.roadobject.Stop;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FacilityManagerTest {

    @Test
    void addFacility_shouldAddNonNullFacility() {
        FacilityManager fm = new FacilityManager("test");

        Facility facility = mock(Facility.class);

        fm.addFacility(facility);

        assertDoesNotThrow(() -> fm.update(1f));
    }

    @Test
    void addFacility_shouldIgnoreNull() {
        FacilityManager fm = new FacilityManager("test");

        fm.addFacility(null);

        assertDoesNotThrow(() -> fm.update(1f));
    }

    @Test
    void update_shouldCallIndustryMethods() {
        FacilityManager fm = new FacilityManager("test");

        Industry industry = mock(Industry.class);

        fm.addFacility(industry);

        fm.update(1f);

        verify(industry).processCargo(1f);
        verify(industry).updateProductivity(1f);
    }

    @Test
    void update_shouldCallTownGeneratePassengers() {
        FacilityManager fm = new FacilityManager("test");

        Town town = mock(Town.class);

        fm.addFacility(town);

        fm.update(1f);

        verify(town).generatePassengers(1f);
    }

    @Test
    void getIndustryByStop_shouldReturnMatchingIndustry() {
        FacilityManager fm = new FacilityManager("test");

        Industry industry = mock(Industry.class);
        Stop stop = mock(Stop.class);

        when(industry.getStop()).thenReturn(stop);

        fm.addFacility(industry);

        Industry result = fm.getIndustryByStop(stop);

        assertEquals(industry, result);
    }

    @Test
    void getIndustryByStop_shouldReturnNull_whenNoMatch() {
        FacilityManager fm = new FacilityManager("test");

        Industry industry = mock(Industry.class);
        Stop stop1 = mock(Stop.class);
        Stop stop2 = mock(Stop.class);

        when(industry.getStop()).thenReturn(stop1);

        fm.addFacility(industry);

        Industry result = fm.getIndustryByStop(stop2);

        assertNull(result);
    }

    @Test
    void getIndustryByStop_shouldReturnNull_whenStopIsNull() {
        FacilityManager fm = new FacilityManager("test");

        Industry result = fm.getIndustryByStop(null);

        assertNull(result);
    }

    @Test
    void getFacilityByTile_shouldReturnFacility() {
        FacilityManager fm = new FacilityManager("test");

        Facility facility = mock(Facility.class);
        FacilityTile tile = mock(FacilityTile.class);

        when(facility.getOccupiedTiles()).thenReturn(List.of(tile));

        fm.addFacility(facility);

        Facility result = fm.getFacilityByTile(tile);

        assertEquals(facility, result);
    }

    @Test
    void getFacilityByTile_shouldReturnNull_whenTileIsNull() {
        FacilityManager fm = new FacilityManager("test");

        assertNull(fm.getFacilityByTile(null));
    }

    @Test
    void getFacilityByTile_shouldReturnNull_whenNoMatch() {
        FacilityManager fm = new FacilityManager("test");

        Facility facility = mock(Facility.class);
        when(facility.getOccupiedTiles()).thenReturn(List.of());

        fm.addFacility(facility);

        assertNull(fm.getFacilityByTile(mock(FacilityTile.class)));
    }
}