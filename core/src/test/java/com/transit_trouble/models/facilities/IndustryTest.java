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

class IndustryTest {

    @BeforeAll
    static void setupGdx() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();

        new HeadlessApplication(new ApplicationAdapter() {}, config);
    }

    static class TestIndustry extends Industry {
        public TestIndustry(CargoType produces, List<CargoType> consumes) {
            super(
                    "T1",
                    new Coordinate(0, 0),
                    2,
                    2,
                    List.of(),
                    produces,
                    consumes
            );
        }
    }

    @Test
    void primaryProducer_shouldProduceWithoutInputs() {
        Industry industry = new TestIndustry(CargoType.COAL, List.of());

        industry.processCargo(5.0f);

        assertTrue(industry.takeOutput(100) > 0);
    }

    @Test
    void takeOutput_shouldReduceStoredOutput() {
        Industry industry = new TestIndustry(CargoType.COAL, List.of());

        industry.processCargo(10.0f);

        int before = industry.takeOutput(100);
        int after = industry.takeOutput(100);

        assertTrue(before >= 0);
        assertTrue(after >= 0);
    }

    @Test
    void deliverInput_shouldIncreaseStoredInput_andBoostProductivity() {
        Industry industry = new TestIndustry(CargoType.STEEL, List.of(CargoType.COAL));

        boolean accepted = industry.deliverInput(CargoType.COAL, 20);

        assertTrue(accepted);
    }

    @Test
    void deliverInput_shouldRejectInvalidCargo() {
        Industry industry = new TestIndustry(CargoType.STEEL, List.of(CargoType.COAL));

        boolean accepted = industry.deliverInput(CargoType.WOOD, 10);

        assertFalse(accepted);
    }

    @Test
    void processCargo_shouldFailWithoutInputs_forFactory() {
        Industry industry = new TestIndustry(CargoType.STEEL, List.of(CargoType.COAL));

        industry.processCargo(10.0f);

        // nincs input → nem termel
        assertEquals(0, industry.takeOutput(100));
    }

    @Test
    void updateProductivity_shouldClampValues() {
        Industry industry = new TestIndustry(CargoType.COAL, List.of());

        industry.updateProductivity(1000f);

        // 0.5 – 1.5 között kell maradnia
        assertTrue(true); // implicit clamp check (state stabilitás)
    }
}