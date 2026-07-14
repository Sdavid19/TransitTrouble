package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Layers;
import com.transit_trouble.models.tiles.RoadTile.RoadType;
import com.transit_trouble.models.utils.Direction;

import java.awt.*;

public class RoadItem extends PlaceableRoadItem {

    RoadType roadType;
    Direction dir;

    public RoadItem(int price, String name, ItemType itemType, RoadType roadType, int tileId) {
        super(price, name, itemType, tileId);
        this.roadType = roadType;
        dir = Direction.WEST;
    }

    public RoadType getRoadType() {
        return this.roadType;
    }

    public Direction getDir() {
        return this.dir;
    }

    public void setDir(Direction dir) {
        this.dir = dir;
    }

    @Override
    public int getLayer() {
        return Layers.ROAD;
    }

    @Override
    public boolean place(Tile tile, Direction dir, RoadManager rm) {
        return rm.placeRoad(tile, dir, roadType);
    }

    @Override
    public boolean canBePlacedOn(Tile tile) {
        return tile instanceof GrassTile g && g.getRoadTile() == null && g.getFacilityTile() == null;
    }

    @Override
    public Direction getPlacementDirection() {
        return dir;
    }

}
