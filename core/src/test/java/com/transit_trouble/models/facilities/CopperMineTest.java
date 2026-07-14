package com.transit_trouble.models.facilities;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CopperMineTest {

    @BeforeAll
    static void setupGdx() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();

        new HeadlessApplication(new ApplicationAdapter() {}, config);
    }

    @Test
    void constructor_shouldHaveNoConsumes() {
        CopperMine mine = new CopperMine(
                "C1",
                new Coordinate(0, 0),
                List.of()
        );

        assertTrue(mine.getConsumes().isEmpty());
    }

    @Test
    void shouldProduceSomethingOverTime() {
        CopperMine mine = new CopperMine(
                "C1",
                new Coordinate(0, 0),
                List.of()
        );

        mine.processCargo(10f);

        assertTrue(mine.takeOutput(100) > 0);
    }

    @Test
    void shouldIncreaseStoredOutput() {
        CopperMine mine = new CopperMine(
                "C1",
                new Coordinate(0, 0),
                List.of()
        );

        mine.processCargo(5f);
        mine.processCargo(5f);

        assertTrue(mine.takeOutput(100) > 0);
    }
}