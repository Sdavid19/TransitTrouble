package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;

public class StraightRoadTile extends RoadTile {

    public StraightRoadTile(int x, int y, Direction dir) {
        super(x, y);

        if(dir == Direction.NORTH || dir == Direction.SOUTH){
            canGoTo.put(Direction.NORTH, true);
            canGoTo.put(Direction.SOUTH, true);
        } else if(dir == Direction.WEST || dir == Direction.EAST){
            canGoTo.put(Direction.WEST, true);
            canGoTo.put(Direction.EAST, true);
        }
    }
}
