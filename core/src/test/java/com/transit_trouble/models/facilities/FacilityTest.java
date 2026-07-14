package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FacilityTest {

    static class TestFacility extends Facility {
        public TestFacility(String id, Coordinate pos, int w, int h, List<FacilityTile> tiles) {
            super(id, pos, w, h, tiles);
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }

        public String getId() {
            return id;
        }
    }

    @Test
    void constructor_shouldSetPositionCorrectly() {
        Coordinate pos = new Coordinate(3, 4);

        Facility f = new TestFacility("F1", pos, 2, 3, List.of());

        assertEquals(pos, f.getPosition());
    }

    @Test
    void constructor_shouldSetWidthAndHeight() {
        Facility f = new TestFacility(
                "F1",
                new Coordinate(0, 0),
                5,
                7,
                List.of()
        );

        assertEquals(5, ((TestFacility) f).getWidth());
        assertEquals(7, ((TestFacility) f).getHeight());
    }

    @Test
    void constructor_shouldCopyOccupiedTilesList() {
        List<FacilityTile> original = new ArrayList<>();

        Facility f = new TestFacility(
                "F1",
                new Coordinate(0, 0),
                2,
                2,
                original
        );

        // original list módosítása nem befolyásolhatja a facility-t
        original.add(null);

        assertEquals(0, f.occupiedTiles.size());
    }

    @Test
    void occupiedTiles_shouldBeImmutable() {
        Facility f = new TestFacility(
                "F1",
                new Coordinate(0, 0),
                2,
                2,
                List.of()
        );

        assertThrows(UnsupportedOperationException.class, () -> {
            f.occupiedTiles.add(null);
        });
    }
}