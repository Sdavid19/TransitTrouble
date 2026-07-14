package com.transit_trouble.managers;

import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.Tile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapManagerTest {

    private MapManager map;

    @BeforeEach
    void setup() {
        map = new MapManager();
    }

    @Test
    void setSizes_createsCorrectArray() {
        map.setSizesAndMakeMap(3, 4);

        assertEquals(3, map.getTiles().length);
        assertEquals(4, map.getTiles()[0].length);
        assertEquals(3, map.getWidth());
        assertEquals(4, map.getHeight());
    }

    @Test
    void createBaseTileById_returnsCorrectTypes() {
        assertTrue(map.createBaseTileById(10,0,0) instanceof GrassTile);
        assertTrue(map.createBaseTileById(70,0,0) instanceof WaterTile);
        assertNull(map.createBaseTileById(65,0,0));
    }

    @Test
    void set_and_get_tile() {
        map.setSizesAndMakeMap(2,2);
        Tile t = new GrassTile(1,1);
        map.setTile(1,1,t);

        assertEquals(t, map.getTile(1,1,0));
    }
}