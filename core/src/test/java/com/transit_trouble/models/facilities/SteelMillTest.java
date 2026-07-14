package com.transit_trouble.models.facilities;


import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SteelMillTest {

    @Test
    void shouldProduceSteel() {
        SteelMill mill = new SteelMill("S1", new Coordinate(0,0), List.of());

        assertEquals(CargoType.STEEL, mill.getProduces());
    }

    @Test
    void shouldRequireIronAndCoal() {
        SteelMill mill = new SteelMill("S1", new Coordinate(0,0), List.of());

        assertTrue(mill.getConsumes().contains(CargoType.IRON_ORE));
        assertTrue(mill.getConsumes().contains(CargoType.COAL));
    }

    @Test
    void shouldProduceWithAllInputs() {
        SteelMill mill = new SteelMill("S1", new Coordinate(0,0), List.of());

        mill.deliverInput(CargoType.IRON_ORE, 20);
        mill.deliverInput(CargoType.COAL, 20);

        mill.processCargo(10f);

        assertTrue(mill.takeOutput(100) > 0);
    }
}