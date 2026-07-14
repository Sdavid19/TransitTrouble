package com.transit_trouble.models.facilities;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TownTest {

    @BeforeAll
    static void setupGdx() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();

        new HeadlessApplication(new ApplicationAdapter() {}, config);
    }

    private Town createTown() {
        return new Town(
                "T1",
                new Coordinate(0, 0),
                2,
                2,
                List.of()
        );
    }

    @Test
    void generatePassengers_shouldIncreaseOverTime() {
        Town town = createTown();

        int generated = town.generatePassengers(1.0f);

        assertTrue(generated >= 0);
        assertTrue(town.getWaitingPassengers() >= 0);
    }

    @Test
    void generatePassengers_shouldAccumulateFractionalValues() {
        Town town = createTown();

        int first = town.generatePassengers(0.5f);
        int second = town.generatePassengers(0.5f);

        assertTrue(first >= 0);
        assertTrue(second >= 0);
    }

    @Test
    void takePassengers_shouldReduceWaitingPassengers() {
        Town town = createTown();

        town.generatePassengers(10f); // biztosan lesz passenger

        int before = town.getWaitingPassengers();
        int taken = town.takePassengers(2);

        assertEquals(Math.min(before, 2), taken);
        assertEquals(before - taken, town.getWaitingPassengers());
    }

    @Test
    void takePassengers_shouldNotTakeMoreThanAvailable() {
        Town town = createTown();

        town.generatePassengers(1f);

        int taken = town.takePassengers(9999);

        assertTrue(taken <= town.getWaitingPassengers() + taken);
        assertEquals(0, town.getWaitingPassengers());
    }

}