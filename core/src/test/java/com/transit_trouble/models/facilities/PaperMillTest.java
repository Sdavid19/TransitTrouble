package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PaperMillTest {

    @Test
    void shouldProducePaper() {
        PaperMill mill = new PaperMill("P1", new Coordinate(0,0), List.of());

        assertEquals(CargoType.PAPER, mill.getProduces());
    }

    @Test
    void shouldRequireWood() {
        PaperMill mill = new PaperMill("P1", new Coordinate(0,0), List.of());

        assertTrue(mill.getConsumes().contains(CargoType.WOOD));
    }



    @Test
    void shouldProduceWithInput() {
        PaperMill mill = new PaperMill("P1", new Coordinate(0,0), List.of());

        mill.deliverInput(CargoType.WOOD, 20);
        mill.processCargo(10f);

        assertTrue(mill.takeOutput(100) > 0);
    }
}