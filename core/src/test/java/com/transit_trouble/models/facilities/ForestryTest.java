package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ForestryTest {

    @Test
    void constructor_shouldSetCorrectCargoType() {
        Forestry forestry = new Forestry(
                "F1",
                new Coordinate(0, 0),
                List.of()
        );

        assertEquals(CargoType.WOOD, forestry.getProduces());
    }
    
    @Test
    void constructor_shouldHaveNoConsumes() {
        Forestry forestry = new Forestry(
                "F1",
                new Coordinate(0, 0),
                List.of()
        );

        assertTrue(forestry.getConsumes().isEmpty());
    }

    @Test
    void shouldProduceWoodOverTime() {
        Forestry forestry = new Forestry(
                "F1",
                new Coordinate(0, 0),
                List.of()
        );

        forestry.processCargo(10f);

        assertTrue(forestry.takeOutput(100) > 0);
    }

    @Test
    void shouldAccumulateProduction() {
        Forestry forestry = new Forestry(
                "F1",
                new Coordinate(0, 0),
                List.of()
        );

        forestry.processCargo(5f);
        forestry.processCargo(5f);

        assertTrue(forestry.takeOutput(100) > 0);
    }
}