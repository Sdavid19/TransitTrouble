package com.transit_trouble.screens.game;

import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.*;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.transit_trouble.models.utils.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TileMapTest {

    private TiledMap createMockMap() {
        TiledMap map = mock(TiledMap.class);

        MapProperties props = new MapProperties();
        props.put("height", 10);
        props.put("width", 15);
        props.put("tileheight", 32);

        when(map.getProperties()).thenReturn(props);

        TiledMapTileSets tileSets = mock(TiledMapTileSets.class);
        when(map.getTileSets()).thenReturn(tileSets);

        return map;
    }

    private TiledMapTileLayer createLayer() {
        return mock(TiledMapTileLayer.class);
    }

    @Test
    void testMapSizeAndTileSize() {
        TileMap tileMap = new TileMap(createMockMap(), mock(OrthogonalTiledMapRenderer.class));

        assertEquals(10, tileMap.getMapHeight());
        assertEquals(15, tileMap.getMapWidth());
        assertEquals(32, tileMap.getTileHeight());
        assertEquals(32, tileMap.getTileWidth());
    }

    @Test
    void testSetTileAt() {
        TiledMap map = createMockMap();

        TiledMapTileLayer layer = createLayer();
        when(map.getLayers()).thenReturn(mock(com.badlogic.gdx.maps.MapLayers.class));
        when(map.getLayers().get(0)).thenReturn(layer);

        TiledMapTile tile = mock(TiledMapTile.class);
        when(map.getTileSets().getTile(1)).thenReturn(tile);

        TileMap tileMap = new TileMap(map, mock(OrthogonalTiledMapRenderer.class));

        tileMap.setTileAt(1, 2, 1, 0, Direction.NORTH);

        verify(layer).setCell(eq(1), eq(2), any());
    }

    @Test
    void testSetTreeAt() {
        TiledMap map = createMockMap();

        TiledMapTileLayer layer = createLayer();
        when(map.getLayers()).thenReturn(mock(com.badlogic.gdx.maps.MapLayers.class));
        when(map.getLayers().get(1)).thenReturn(layer);

        TiledMapTile tile = mock(TiledMapTile.class);
        when(map.getTileSets().getTile(anyInt())).thenReturn(tile);

        TileMap tileMap = new TileMap(map, mock(OrthogonalTiledMapRenderer.class));

        tileMap.setTreeAt(3, 4, 2);

        verify(layer).setCell(eq(3), eq(4), any());
    }

    @Test
    void testGetTileFromBase() {
        TiledMap map = createMockMap();

        TiledMapTileLayer layer = mock(TiledMapTileLayer.class);
        TiledMapTileLayer.Cell cell = mock(TiledMapTileLayer.Cell.class);
        TiledMapTile tile = mock(TiledMapTile.class);

        when(map.getLayers()).thenReturn(mock(com.badlogic.gdx.maps.MapLayers.class));
        when(map.getLayers().get(0)).thenReturn(layer);

        when(layer.getCell(1, 1)).thenReturn(cell);
        when(cell.getTile()).thenReturn(tile);
        when(tile.getId()).thenReturn(42);

        TileMap tileMap = new TileMap(map, mock(OrthogonalTiledMapRenderer.class));

        assertEquals(42, tileMap.getTileFromBase(1, 1));
    }

    @Test
    void testGetTileFromSecondLayerNullSafe() {
        TiledMap map = createMockMap();

        TiledMapTileLayer layer = mock(TiledMapTileLayer.class);

        when(map.getLayers()).thenReturn(mock(com.badlogic.gdx.maps.MapLayers.class));
        when(map.getLayers().get(1)).thenReturn(layer);

        when(layer.getCell(1, 1)).thenReturn(null);

        TileMap tileMap = new TileMap(map, mock(OrthogonalTiledMapRenderer.class));

        assertEquals(-1, tileMap.getTileFromSecondLayer(1, 1));
    }

    @Test
    void testGetTileFromSecondLayerValid() {
        TiledMap map = createMockMap();

        TiledMapTileLayer layer = mock(TiledMapTileLayer.class);
        TiledMapTileLayer.Cell cell = mock(TiledMapTileLayer.Cell.class);
        TiledMapTile tile = mock(TiledMapTile.class);

        when(map.getLayers()).thenReturn(mock(com.badlogic.gdx.maps.MapLayers.class));
        when(map.getLayers().get(1)).thenReturn(layer);

        when(layer.getCell(1, 1)).thenReturn(cell);
        when(cell.getTile()).thenReturn(tile);
        when(tile.getId()).thenReturn(99);

        TileMap tileMap = new TileMap(map, mock(OrthogonalTiledMapRenderer.class));

        assertEquals(99, tileMap.getTileFromSecondLayer(1, 1));
    }

    @Test
    void testDispose() {
        TiledMap map = mock(TiledMap.class);
        OrthogonalTiledMapRenderer renderer = mock(OrthogonalTiledMapRenderer.class);

        TileMap tileMap = new TileMap(map, renderer);

        tileMap.dispose();

        verify(map).dispose();
        verify(renderer).dispose();
    }
}