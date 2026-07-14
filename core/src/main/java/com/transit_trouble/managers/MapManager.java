package com.transit_trouble.managers;

import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.Tile;

/**
 * Manages the fundamental 2D grid representation of the game world.
 * Handles the creation, storage, and retrieval of base tiles (e.g., Grass, Water).
 */
public class MapManager {
    private int width;
    private int height;
    private Tile[][] tiles;

    public int getWidth(){
        return this.width;
    }

    public int getHeight(){
        return this.height;
    }

    /**
     * Initializes the map grid with the specified dimensions.
     *
     * @param width  The width of the map in tiles.
     * @param height The height of the map in tiles.
     */
    public void setSizesAndMakeMap(int width, int height){
        this.width = width;
        this.height = height;
        tiles = new Tile[width][height];
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    /**
     * Factory method that creates the appropriate base Tile object based on its ID from the Tiled map.
     * IDs below 70 (excluding 65) generate GrassTiles, while 70 and above generate WaterTiles.
     *
     * @param id The tile ID defined in the Tiled map data.
     * @param x  The X coordinate on the grid.
     * @param y  The Y coordinate on the grid.
     * @return The instantiated Tile object, or null if the ID is unrecognized.
     */
    public Tile createBaseTileById(int id, int x, int y){
        Tile tile = null;
        if (id < 70 && id != 65) {
            tile = new GrassTile(x, y);
        }
        if(id >= 70){
            tile = new WaterTile(x, y);
        }
        return tile;
    }

    /**
     * Places a specific tile at the given grid coordinates.
     *
     * @param x    The X coordinate on the grid.
     * @param y    The Y coordinate on the grid.
     * @param tile The tile to be placed.
     */
    public void setTile(int x, int y, Tile tile) {
        tiles[x][y] = tile;
    }

    /**
     * Retrieves the tile located at the specified coordinates.
     *
     * @param x     The X coordinate on the grid.
     * @param y     The Y coordinate on the grid.
     * @param layer The layer index (currently unused in this method context, defaults to base layer).
     * @return The Tile at the specified location.
     */
    public Tile getTile(int x, int y, int layer){
        return tiles[x][y];
    }

    public void setTiles(Tile[][] tiles) {
        this.tiles = tiles;
    }

}