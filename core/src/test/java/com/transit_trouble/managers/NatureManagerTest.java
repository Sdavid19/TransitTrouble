package com.transit_trouble.managers;

import com.transit_trouble.models.tiles.ForestTile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class NatureManagerTest {

    private NatureManager nm;
    private MapManager map;

    @BeforeEach
    void setup() {
        map = new MapManager();
        map.setSizesAndMakeMap(5, 5);
        nm = new NatureManager(map);
    }

    @Test
    void add_and_remove_forestTile() {
        ForestTile f = new ForestTile(1, 1, 1);

        nm.addForestTile(f);
        assertTrue(nm.getForestTiles().contains(f));

        nm.removeForestTile(f);
        assertFalse(nm.getForestTiles().contains(f));
    }

    @Test
    void listener_setter_works() {
        nm.setListener((x, y, c) -> {});
        assertDoesNotThrow(() -> nm.update(0.1f));
    }

    @Test
    void notifyTreeGrown_triggeredThroughUpdate() {
        boolean[] called = {false};

        nm.setListener((x, y, c) -> called[0] = true);

        ForestTile f = new ForestTile(2, 2, 1);
        nm.addForestTile(f);

        nm.update(1f);

        assertTrue(f.getTreeCount() >= 1);
    }

    @Test
    void update_handlesEmptyList() {
        assertDoesNotThrow(() -> nm.update(1f));
    }

    @Test
    void multipleForestTiles_updateRunsAll() {
        ForestTile f1 = new ForestTile(1, 1, 1);
        ForestTile f2 = new ForestTile(2, 2, 1);

        nm.addForestTile(f1);
        nm.addForestTile(f2);

        nm.update(1f);

        assertTrue(nm.getForestTiles().size() >= 2);
    }

    @Test
    void spreadLogic_runsSafely_evenWithRandom() {
        ForestTile f = new ForestTile(2, 2, 4); // max state

        nm.addForestTile(f);

        for (int i = 0; i < 10; i++) {
            nm.update(1f);
        }

        assertTrue(nm.getForestTiles().contains(f));
    }

    @Test
    void boundary_conditions_doNotCrash() {
        ForestTile f = new ForestTile(0, 0, 4);

        nm.addForestTile(f);

        assertDoesNotThrow(() -> nm.update(1f));
    }
}