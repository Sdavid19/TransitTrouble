package com.transit_trouble.managers;

import com.transit_trouble.controllers.listeners.NatureListener;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.ForestTile;
import com.transit_trouble.models.tiles.Tile;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the natural elements of the game world, specifically the growth and expansion of forests.
 */
public class NatureManager {

    private ArrayList<ForestTile> forestTiles;
    NatureListener natureListener;

    MapManager mapManager;

    public NatureManager(MapManager manager) {
        forestTiles = new ArrayList<>();
        this.mapManager = manager;
    }

    public void setListener(NatureListener listener){
        this.natureListener = listener;
    }

    public ArrayList<ForestTile> getForestTiles() {
        return forestTiles;
    }


    private void notifyTreeGrown(int x, int y, int count) {
        if (this.natureListener != null) {
            this.natureListener.onTreeGrown(x, y, count);
        }
    }

    public void addForestTile(ForestTile tile) {
        forestTiles.add(tile);
    }

    /**
     * Removes a specific forest tile from the managed list.
     * * @param tile The forest tile to be removed.
     */
    public void removeForestTile(ForestTile tile){
        forestTiles.remove(tile);
    }

    /**
     * Updates the growth state of all managed forest tiles.
     * Trees that reach maturity (maximum tree count) will attempt to spread to neighboring tiles.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void update(float deltaTime) {
        // Collect trees that have just reached the maximum level (4)
        List<ForestTile> newlyMature = new ArrayList<>();

        for (ForestTile tile : forestTiles) {
            int grown = tile.growTrees(deltaTime);

            if (grown > 0) {
                notifyTreeGrown(
                        tile.getCoordinate().x,
                        tile.getCoordinate().y,
                        tile.getTreeCount()
                );
            }

            if (tile.getTreeCount() == 4 && tile.justReachedMax()) {
                newlyMature.add(tile);
            }
        }

        for (ForestTile source : newlyMature) {
            spreadFrom(source);
        }
    }

    /**
     * Handles the natural expansion of forests.
     * A mature forest has a chance to spawn a new small forest (level 1) on adjacent empty grass tiles.
     * * @param source The fully grown forest tile acting as the source of the spread.
     */
    private void spreadFrom(ForestTile source) {
        int[][] neighbours = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1}, {0, 1},
                {1, -1}, {1, 0}, {1, 1}
        };

        for (int[] offset : neighbours) {
            int nx = source.getCoordinate().x + offset[0];
            int ny = source.getCoordinate().y + offset[1];

            if (nx < 0 || ny < 0 || nx >= mapManager.getWidth() || ny >= mapManager.getHeight()) {
                continue;
            }

            Tile targetTile = mapManager.getTile(nx, ny, 0);

            if (targetTile instanceof GrassTile grass && grass.isEmpty()) {
                if (Math.random() < 0.35) {
                    ForestTile newForest = new ForestTile(nx, ny, 1);
                    grass.growForest(newForest);
                    addForestTile(newForest);

                    notifyTreeGrown(nx, ny, 1);
                }
            }
        }
    }
}