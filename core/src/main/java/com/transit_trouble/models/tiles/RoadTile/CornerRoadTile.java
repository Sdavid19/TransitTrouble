package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;

public class CornerRoadTile extends RoadTile{

    public CornerRoadTile(int x, int y, Direction dir) {
        super(x, y);
        switch (dir) {
            case NORTH:
                canGoTo.put(Direction.NORTH, true);
                canGoTo.put(Direction.WEST, true);
                break;
            case SOUTH:
                canGoTo.put(Direction.SOUTH, true);
                canGoTo.put(Direction.EAST, true);
                break;
            case WEST:
                canGoTo.put(Direction.SOUTH, true);
                canGoTo.put(Direction.WEST, true);
                break;
            case EAST:
                canGoTo.put(Direction.NORTH, true);
                canGoTo.put(Direction.EAST, true);
                break;
        }
    }

}
