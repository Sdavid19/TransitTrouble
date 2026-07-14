package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Layers;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;

import java.awt.*;

public class BridgeItem extends PlaceableRoadItem {

    BridgeType bridgeType;
    Direction dir;

    public BridgeItem(int price, String name, ItemType itemType, BridgeType bridgeType, int tileId) {
        super(price, name, itemType, tileId);
        this.bridgeType = bridgeType;
        dir = Direction.WEST;
    }

    public BridgeType getBridgeType() {
        return this.bridgeType;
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
    public Direction getPlacementDirection() {
        return this.dir;
    }

    @Override
    public boolean place(Tile tile, Direction dir, RoadManager rm) {
        return rm.placeBridge(tile, dir, bridgeType);
    }

    @Override
    public boolean canBePlacedOn(Tile tile) {
        return tile instanceof WaterTile w && w.getBridgeTile() == null;
    }

}
