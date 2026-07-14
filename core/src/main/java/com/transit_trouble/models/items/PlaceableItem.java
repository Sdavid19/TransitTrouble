package com.transit_trouble.models.items;

import com.transit_trouble.models.tiles.RoadTile.RoadType;
import com.transit_trouble.models.utils.Direction;

public class PlaceableItem extends Item {

    protected int tileId;

    public PlaceableItem(int price, String name, ItemType itemType, int tileId) {
        super(price, name, itemType);
        this.tileId = tileId;
    }

    public int getTileId(){
        return this.tileId;
    }
}
