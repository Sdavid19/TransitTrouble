package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.utils.Layers;
import com.transit_trouble.models.tiles.RoadObjectType;

import java.awt.*;

public class RoadObjectItem extends PlaceableRoadItem {

    private RoadObjectType roadObjectType;
    private int layer;

    public RoadObjectItem(int price, String name, ItemType itemType, RoadObjectType roadObjectType, int tileId) {
        super(price, name, itemType, tileId);
        this.roadObjectType = roadObjectType;

        if (roadObjectType == RoadObjectType.TRAFFIC_LIGHT) {
            this.layer = Layers.ROAD_OBJECT;
        } else if (roadObjectType == RoadObjectType.STOP) {
            this.layer = Layers.ROAD;
        }
    }

    @Override
    public int getLayer() {
        return this.layer;
    }

    public RoadObjectType getRoadObjectType(){
        return  this.roadObjectType;
    }

    @Override
    public Direction getPlacementDirection() {
        return Direction.WEST;
    }

    @Override
    public boolean place(Tile tile, Direction dir, RoadManager rm) {
        if (roadObjectType == RoadObjectType.TRAFFIC_LIGHT) {
            return rm.placeTrafficLight(tile.getCoordinate());
        } else if (roadObjectType == RoadObjectType.STOP) {
            return rm.placeStop(tile);
        }
        return false;
    }

    @Override
    public boolean canBePlacedOn(Tile tile) {
        if(!(tile instanceof GrassTile g)) return false;

        if(roadObjectType == RoadObjectType.TRAFFIC_LIGHT){
            if(g.getRoadTile() == null) return false;
            if(g.getRoadTile().getOutCount() < 3) return false;
        }

        return true;
    }
}
