package com.transit_trouble.models.tiles.BridgeTile;

import com.transit_trouble.models.bridge.Bridge;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.utils.Direction;

public class BridgeTile extends RoadTile {

    private BridgeType bridgeType;
    private Bridge bridge;

    public BridgeTile(int x, int y, Direction dir,  BridgeType bridgeType) {
        super(x, y);
        this.bridgeType = bridgeType;

        if(dir == Direction.NORTH || dir == Direction.SOUTH){
            canGoTo.put(Direction.NORTH, true);
            canGoTo.put(Direction.SOUTH, true);
        } else if(dir == Direction.WEST || dir == Direction.EAST){
            canGoTo.put(Direction.WEST, true);
            canGoTo.put(Direction.EAST, true);
        }

    }

    public void setBridge(Bridge bridge){
        this.bridge = bridge;
    }

    public Bridge getBridge(){
        return bridge;
    }

    public BridgeType getBridgeType(){
        return bridgeType;
    }


}
