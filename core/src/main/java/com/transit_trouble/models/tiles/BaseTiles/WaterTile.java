package com.transit_trouble.models.tiles.BaseTiles;

import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.Tile;

public class WaterTile extends Tile {

    private BridgeTile bridgeTile;

    public WaterTile(int x, int y) {
        super(x, y);
    }

    public BridgeTile getBridgeTile() {
        return bridgeTile;
    }

    public void addBridge(BridgeTile bridgeTile) {
        this.bridgeTile = bridgeTile;
    }

    public void removeBridge() {
        this.bridgeTile = null;
    }

}
