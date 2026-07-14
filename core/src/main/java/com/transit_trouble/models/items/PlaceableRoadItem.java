package com.transit_trouble.models.items;

import com.transit_trouble.managers.RoadManager;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;

public abstract class PlaceableRoadItem extends PlaceableItem {

    public PlaceableRoadItem(int price, String name, ItemType type, int tileId) {
        super(price, name, type, tileId);
    }

    public abstract int getLayer();

    public abstract Direction getPlacementDirection();

    public abstract boolean place(Tile tile, Direction dir, RoadManager rm);

    public abstract boolean canBePlacedOn(Tile tile);
}
