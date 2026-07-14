package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;

import java.awt.*;

public class DeleteItem extends PlaceableItem{

    public DeleteItem(int price, String name, ItemType type, int tileId) {
        super(price, name, type, tileId);
    }

    public DeleteResult delete(Tile baseTile, RoadManager rm){
        return rm.remove(baseTile);
    }

}
