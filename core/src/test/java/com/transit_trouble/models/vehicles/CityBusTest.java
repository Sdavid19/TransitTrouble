package com.transit_trouble.models.vehicles;

import com.transit_trouble.screens.game.Asset;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityBusTest {

    @Test
    void constructor_setsPropertiesCorrectly() {
        CityBus bus = new CityBus("bus1");

        assertEquals(2.0f, bus.getBaseSpeed());
        assertEquals(40, bus.getCapacity());
    }

    @Test
    void getAsset_returnsCityBusAsset() {
        CityBus bus = new CityBus("bus1");

        assertEquals(Asset.CITY_BUS, bus.getAsset());
    }
}