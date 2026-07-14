package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IndustryTypeTest {

    @Test
    void fromId_shouldReturnCorrectType() {
        assertEquals(IndustryType.COAL_MINE, IndustryType.fromId(19));
        assertEquals(IndustryType.PAPER_MILL, IndustryType.fromId(3));
        assertEquals(IndustryType.STEEL_MILL, IndustryType.fromId(1));
        assertEquals(IndustryType.IRON_MINE, IndustryType.fromId(5));
        assertEquals(IndustryType.COPPER_MINE, IndustryType.fromId(17));
        assertEquals(IndustryType.FORESTRY, IndustryType.fromId(23));
    }

    @Test
    void fromId_shouldReturnNull_forUnknownId() {
        assertNull(IndustryType.fromId(999));
    }

    @Test
    void create_shouldInstantiateCorrectIndustry() {
        Industry industry = IndustryType.COAL_MINE.create(
                new Coordinate(0, 0),
                List.of()
        );

        assertInstanceOf(CoalMine.class, industry);
    }

    @Test
    void create_shouldSetCorrectClassTypes() {
        assertInstanceOf(PaperMill.class, IndustryType.PAPER_MILL.create(new Coordinate(0, 0), List.of()));
        assertInstanceOf(SteelMill.class, IndustryType.STEEL_MILL.create(new Coordinate(0, 0), List.of()));
        assertInstanceOf(IronMine.class, IndustryType.IRON_MINE.create(new Coordinate(0, 0), List.of()));
        assertInstanceOf(CopperMine.class, IndustryType.COPPER_MINE.create(new Coordinate(0, 0), List.of()));
        assertInstanceOf(Forestry.class, IndustryType.FORESTRY.create(new Coordinate(0, 0), List.of()));
    }

    @Test
    void tileIds_shouldNotBeEmpty() {
        for (IndustryType type : IndustryType.values()) {
            assertFalse(type.getTileIds().isEmpty());
        }
    }
}