package com.transit_trouble.loaders;

import com.transit_trouble.managers.GameManager;
import com.transit_trouble.models.facilities.*;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.facilities.types.TownType;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.ForestTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.types.ForestType;
import com.transit_trouble.models.vehicles.Coordinate;
import com.transit_trouble.screens.game.TileMap;

import java.util.ArrayList;
import java.util.List;

/**
 * Responsible for parsing and loading the map layout from a TiledMap structure.
 * Initializes base terrain tiles, forests, industries, and towns based on tile IDs.
 */
public class MapLoader {

    private final GameManager gm;
    private final TileMap tileMap;

    public MapLoader(GameManager gm, TileMap tileMap) {
        this.gm = gm;
        this.tileMap = tileMap;
    }

    /**
     * Orchestrates the complete map loading process.
     * Loads the base terrain layer first, followed by objects and facilities.
     */
    public void loadMap() {
        this.loadBaseLayer();
        this.loadSecondLayer();
    }

    /**
     * Parses the second layer of the Tiled map, which contains objects like trees,
     * industries, and towns. Marks visited tiles to prevent duplicate loading of multi-tile structures.
     */
    public void loadSecondLayer() {

        boolean[][] visited = new boolean[tileMap.getMapWidth()][tileMap.getMapHeight()];

        for (int i = 0; i < tileMap.getMapWidth(); i++) {
            for (int j = 0; j < tileMap.getMapHeight(); j++) {

                if (visited[i][j]) continue;

                Tile tile = this.gm.mapManager.getTile(i,j, 0);

                loadTreeTile(i, j, tile);
                loadIndustries(i, j, visited, tile);
                loadTown(i, j, visited);
            }
        }
    }

    /**
     * Parses the base layer of the Tiled map (grass, water, etc.) and populates the MapManager.
     */
    private void loadBaseLayer(){
        for (int i = 0; i < tileMap.getMapWidth(); i++) {
            for (int j = 0; j < tileMap.getMapHeight(); j++) {
                int id = tileMap.getTileFromBase(i, j);
                Tile tile = gm.mapManager.createBaseTileById(id, i, j);
                this.gm.mapManager.setTile(i, j, tile);
            }
        }
    }

    /**
     * Detects and initializes 2x2 industry facilities based on tile IDs.
     *
     * @param i       The X coordinate on the grid.
     * @param j       The Y coordinate on the grid.
     * @param visited A boolean matrix tracking already processed tiles.
     * @param tile    The base tile at the current coordinates.
     */
    private void loadIndustries(int i, int j, boolean[][] visited, Tile tile) {

        if (visited[i][j] && !(tile instanceof GrassTile)) return;

        int id = tileMap.getTileFromSecondLayer(i, j);

        IndustryType type = IndustryType.fromId(id);
        if (type == null) return;

        if (i + 1 >= tileMap.getMapWidth() || j + 1 >= tileMap.getMapHeight()) return;

        List<FacilityTile> tiles = List.of(
                new FacilityTile(i, j),
                new FacilityTile(i + 1, j),
                new FacilityTile(i, j + 1),
                new FacilityTile(i + 1, j + 1)
        );

        Industry industry = type.create(new Coordinate(i, j), tiles);

        if (industry == null) return;

        for (FacilityTile t : tiles) {

            int tId = tileMap.getTileFromSecondLayer(i, j);
            if(tId != id) return;

            t.setFacility(industry);

            int x = t.getCoordinate().getX();
            int y = t.getCoordinate().getY();

            visited[x][y] = true;

            Tile baseTile = this.gm.mapManager.getTile(x, y, 0);

            if (baseTile instanceof GrassTile grass) {
                grass.addFacilityTile(t);

            }
        }

        gm.facilityManager.addFacility(industry);
    }

    /**
     * Loads forest elements (trees) onto a grass tile based on the map ID.
     *
     * @param i    The X coordinate on the grid.
     * @param j    The Y coordinate on the grid.
     * @param tile The base tile at the current coordinates.
     */
    public void loadTreeTile(int i, int j, Tile tile) {

        int id = tileMap.getTileFromSecondLayer(i, j);
        ForestType type = ForestType.fromId(id);

        if (tile instanceof GrassTile g && ForestType.isForest(id)) {

            ForestTile fTile = new ForestTile(i, j, type.getTreeCount());

            g.growForest(fTile);
            this.gm.natureManager.addForestTile(fTile);
        }
    }

    /**
     * Calculates the dimension (size x size) of a town by searching for matching contiguous tile IDs.
     *
     * @param i  The starting X coordinate.
     * @param j  The starting Y coordinate.
     * @param id The tile ID associated with the town.
     * @return The square size of the town.
     */
    private int getTownSize(int i, int j, int id) {

        int size = 1;

        while (true) {

            int next = size + 1;

            if (i + next > tileMap.getMapWidth()) return size;
            if (j + next > tileMap.getMapHeight()) return size;

            for (int x = i; x < i + next; x++) {
                for (int y = j; y < j + next; y++) {

                    int tileId = tileMap.getTileFromSecondLayer(x, y);
                    if (tileId != id) {
                        return size;
                    }
                }
            }

            size = next;
        }
    }

    /**
     * Detects and initializes dynamically sized town facilities.
     *
     * @param i       The X coordinate on the grid.
     * @param j       The Y coordinate on the grid.
     * @param visited A boolean matrix tracking already processed tiles.
     */
    private void loadTown(int i, int j, boolean[][] visited) {

        if (visited[i][j]) return;

        int id = tileMap.getTileFromSecondLayer(i, j);

        if (!TownType.isTownTile(id)) return;

        int size = getTownSize(i, j, id);

        List<FacilityTile> tiles = new ArrayList<>();

        for (int x = i; x < i + size; x++) {
            for (int y = j; y < j + size; y++) {

                FacilityTile t = new FacilityTile(x, y);
                tiles.add(t);

                visited[x][y] = true;
            }
        }

        Town town = new Town(
                "Town_" + i + "_" + j,
                new Coordinate(i, j),
                size,
                size,
                tiles
        );

        for (FacilityTile t : tiles) {

            t.setFacility(town);

            int x = t.getCoordinate().getX();
            int y = t.getCoordinate().getY();

            Tile baseTile = gm.mapManager.getTile(x, y, 0);

            if (baseTile instanceof GrassTile grass) {
                grass.addFacilityTile(t);
            }
        }

        gm.facilityManager.addFacility(town);
    }
}