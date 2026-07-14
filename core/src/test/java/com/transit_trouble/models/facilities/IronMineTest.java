package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IronMineTest {

    @Test
    void shouldProduceIronOre() {
        IronMine mine = new IronMine("I1", new Coordinate(0,0), List.of());

        assertEquals(CargoType.IRON_ORE, mine.getProduces());
    }

    @Test
    void shouldHaveNoConsumes() {
        IronMine mine = new IronMine("I1", new Coordinate(0,0), List.of());

        assertTrue(mine.getConsumes().isEmpty());
    }

    @Test
    void shouldProduceOverTime() {
        IronMine mine = new IronMine("I1", new Coordinate(0,0), List.of());

        mine.processCargo(10f);

        assertTrue(mine.takeOutput(100) > 0);
    }
}