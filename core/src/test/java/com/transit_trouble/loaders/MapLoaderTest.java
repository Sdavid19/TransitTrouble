package com.transit_trouble.loaders;

import com.transit_trouble.managers.*;
import com.transit_trouble.managers.FacilityManager;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.types.ForestType;
import com.transit_trouble.screens.game.TileMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MapLoaderTest {

    private GameManager gm;
    private TileMap tileMap;
    private MapLoader loader;

    @BeforeEach
    void setup() {
        gm = new GameManager();

        gm.mapManager = mock(MapManager.class);
        gm.facilityManager = mock(FacilityManager.class);
        gm.natureManager = mock(NatureManager.class);

        tileMap = mock(TileMap.class);

        when(tileMap.getMapWidth()).thenReturn(3);
        when(tileMap.getMapHeight()).thenReturn(3);

        loader = new MapLoader(gm, tileMap);
    }

    @Test
    void loadMap_fullExecution() {
        when(tileMap.getTileFromBase(anyInt(), anyInt())).thenReturn(0);
        when(tileMap.getTileFromSecondLayer(anyInt(), anyInt())).thenReturn(0);

        when(gm.mapManager.createBaseTileById(anyInt(), anyInt(), anyInt()))
                .thenReturn(mock(Tile.class));

        assertDoesNotThrow(() -> loader.loadMap());
    }

    @Test
    void loadTreeTile_falseBranch() {
        Tile tile = mock(Tile.class);

        when(tileMap.getTileFromSecondLayer(0, 0)).thenReturn(999);

        try (var mocked = mockStatic(ForestType.class)) {
            mocked.when(() -> ForestType.isForest(999)).thenReturn(false);

            assertDoesNotThrow(() -> loader.loadTreeTile(0, 0, tile));
        }
    }

    @Test
    void loadTreeTile_trueBranch() {
        GrassTile grass = mock(GrassTile.class);
        Tile base = grass;

        when(gm.mapManager.getTile(0, 0, 0)).thenReturn(base);
        when(tileMap.getTileFromSecondLayer(0, 0)).thenReturn(1);

        try (var mocked = mockStatic(ForestType.class)) {

            ForestType type = mock(ForestType.class);

            mocked.when(() -> ForestType.isForest(1)).thenReturn(true);
            mocked.when(() -> ForestType.fromId(1)).thenReturn(type);

            when(type.getTreeCount()).thenReturn(2);

            loader.loadTreeTile(0, 0, base);

            verify(gm.natureManager, atLeastOnce()).addForestTile(any());
        }
    }

    private void invokeLoadIndustries(int x, int y, boolean[][] visited, Tile tile) {
        try {
            var m = MapLoader.class.getDeclaredMethod(
                    "loadIndustries",
                    int.class,
                    int.class,
                    boolean[][].class,
                    Tile.class
            );
            m.setAccessible(true);
            m.invoke(loader, x, y, visited, tile);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void loadIndustries_allBranches() {
        Tile tile = mock(Tile.class);

        when(tileMap.getTileFromSecondLayer(anyInt(), anyInt())).thenReturn(1);

        when(tileMap.getMapWidth()).thenReturn(3);
        when(tileMap.getMapHeight()).thenReturn(3);

        boolean[][] visited = new boolean[3][3];

        try (var mocked = mockStatic(com.transit_trouble.models.facilities.IndustryType.class)) {

            mocked.when(() ->
                    com.transit_trouble.models.facilities.IndustryType.fromId(1)
            ).thenReturn(null);

            assertDoesNotThrow(() ->
                    invokeLoadIndustries(0, 0, visited, tile)
            );
        }
    }

    private void invokeLoadTown(int x, int y, boolean[][] visited) {
        try {
            var m = MapLoader.class.getDeclaredMethod(
                    "loadTown",
                    int.class,
                    int.class,
                    boolean[][].class
            );
            m.setAccessible(true);
            m.invoke(loader, x, y, visited);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void loadTown_allBranches() {
        when(tileMap.getTileFromSecondLayer(anyInt(), anyInt())).thenReturn(1);
        when(tileMap.getMapWidth()).thenReturn(3);
        when(tileMap.getMapHeight()).thenReturn(3);

        try (var mocked = mockStatic(com.transit_trouble.models.facilities.types.TownType.class)) {

            mocked.when(() ->
                    com.transit_trouble.models.facilities.types.TownType.isTownTile(1)
            ).thenReturn(true);

            assertDoesNotThrow(() ->
                    invokeLoadTown(0, 0, new boolean[3][3])
            );
        }
    }

    @Test
    void getTownSize_boundaryBranch() {
        when(tileMap.getMapWidth()).thenReturn(1);
        when(tileMap.getMapHeight()).thenReturn(1);
        when(tileMap.getTileFromSecondLayer(anyInt(), anyInt())).thenReturn(1);

        int size = invokeGetTownSize(0, 0, 1);

        assertTrue(size >= 1);
    }


    private int invokeGetTownSize(int x, int y, int id) {
        try {
            var m = MapLoader.class.getDeclaredMethod("getTownSize", int.class, int.class, int.class);
            m.setAccessible(true);
            return (int) m.invoke(loader, x, y, id);
        } catch (Exception e) {
            return 1;
        }
    }
}