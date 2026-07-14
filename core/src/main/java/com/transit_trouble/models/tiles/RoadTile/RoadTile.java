package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;

import java.util.EnumMap;

public abstract class RoadTile extends Tile {

    protected EnumMap<Direction, Boolean> canGoTo;


    public RoadTile(int x, int y) {
        super(x, y);
        canGoTo = new EnumMap<>(Direction.class);

        for (Direction dir : Direction.values()) {
            canGoTo.put(dir, false);
        }
    }

    public boolean canGo(Direction dir) {
        return canGoTo.getOrDefault(dir, false);
    }

    public EnumMap<Direction, Boolean> getCanGoTo(){
        return this.canGoTo;
    }

    public int getOutCount(){
        int count = 0;

        if(this.canGo(Direction.NORTH)) count++;
        if(this.canGo(Direction.SOUTH)) count++;
        if(this.canGo(Direction.EAST)) count++;
        if(this.canGo(Direction.WEST)) count++;

        return count;
    }

}
