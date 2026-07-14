package com.transit_trouble.managers;

import com.transit_trouble.models.items.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShopManagerTest {

    @Test
    void items_areInitialized() {
        ShopManager shop = new ShopManager();

        assertFalse(shop.getItems().isEmpty());
    }

    @Test
    void containsCoreItemTypes() {
        ShopManager shop = new ShopManager();

        boolean hasRoad = shop.getItems().stream().anyMatch(i -> i instanceof RoadItem);
        boolean hasBridge = shop.getItems().stream().anyMatch(i -> i instanceof BridgeItem);
        boolean hasVehicle = shop.getItems().stream().anyMatch(i -> i instanceof VehicleItem);

        assertTrue(hasRoad);
        assertTrue(hasBridge);
        assertTrue(hasVehicle);
    }
}