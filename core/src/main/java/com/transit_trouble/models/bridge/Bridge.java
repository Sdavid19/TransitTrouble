package com.transit_trouble.models.bridge;

import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;

import java.util.ArrayList;

public class Bridge {
    private ArrayList<BridgeTile> bridgeTiles;
    private int maxDistance;
    private BridgeType bridgeType;
    private float speedLimit;

    public Bridge(BridgeType bridgeType, float speedLimit) {
        this.bridgeType = bridgeType;
        this.speedLimit = speedLimit;
        bridgeTiles = new ArrayList<>();

        if(bridgeType == BridgeType.WOODEN){
            maxDistance = 6;
            this.speedLimit = 0.7f;
        }
        else if(bridgeType == BridgeType.STONE){
            maxDistance = 8;
            this.speedLimit = 1.0f;
        }
        else if(bridgeType == BridgeType.STEEL_SUSPENSION){
            maxDistance = 10;
            this.speedLimit = 1.2f;
        }

    }

    public int getMaxDistance(){
        return maxDistance;
    }

    public float getSpeedLimit() {
        return speedLimit;
    }

    public ArrayList<BridgeTile> getBridgeTiles(){
        return bridgeTiles;
    }

    public void addToBridge(BridgeTile tile){
        bridgeTiles.add(tile);
        tile.setBridge(this);
    }

    public boolean deleteBridgeTile(BridgeTile tile){
        boolean deleted = bridgeTiles.removeIf(b -> tile.getCoordinate().equals(b.getCoordinate()));
        return deleted;
    }


}
