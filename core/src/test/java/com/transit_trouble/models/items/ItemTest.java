package com.transit_trouble.models.items;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    private static class TestItem extends Item {
        public TestItem(int price, String name, ItemType type) {
            super(price, name, type);
        }
    }

    @Test
    void constructor_shouldStoreValuesCorrectly() {
        Item item = new TestItem(100, "Road", ItemType.ROAD);

        assertEquals(100, item.getPrice());
        assertEquals("Road", item.getName());
        assertEquals(ItemType.ROAD, item.getType());
    }

    @Test
    void getters_shouldReturnSameValues() {
        Item item = new TestItem(50, "Vehicle", ItemType.VEHICLE);

        assertEquals(50, item.getPrice());
        assertEquals("Vehicle", item.getName());
        assertEquals(ItemType.VEHICLE, item.getType());
    }
}