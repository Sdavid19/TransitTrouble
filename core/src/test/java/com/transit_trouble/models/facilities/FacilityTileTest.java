package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FacilityTileTest {

    @Test
    void constructor_shouldSetCoordinateCorrectly() {
        FacilityTile tile = new FacilityTile(3, 5);

        assertEquals(new Coordinate(3, 5), tile.getCoordinate());
    }

    @Test
    void facility_shouldBeNullByDefault() {
        FacilityTile tile = new FacilityTile(0, 0);

        assertNull(tile.getFacility());
    }

    @Test
    void setFacility_shouldStoreFacilityReference() {
        FacilityTile tile = new FacilityTile(0, 0);

        Facility facility = new Facility(
                "F1",
                new Coordinate(0, 0),
                1,
                1,
                java.util.List.of()
        ) {};
        // anonymous class mert Facility abstract

        tile.setFacility(facility);

        assertEquals(facility, tile.getFacility());
    }

    @Test
    void setFacility_shouldOverridePreviousFacility() {
        FacilityTile tile = new FacilityTile(0, 0);

        Facility f1 = new Facility("A", new Coordinate(0,0),1,1, List.of()) {};
        Facility f2 = new Facility("B", new Coordinate(1,1),1,1,List.of()) {};

        tile.setFacility(f1);
        tile.setFacility(f2);

        assertEquals(f2, tile.getFacility());
    }
}