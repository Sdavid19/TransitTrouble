package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;

public class PartIntersectionRoadTile extends IntersectionRoadTile {

    public PartIntersectionRoadTile(int x, int y, Direction dir) {
        super(x, y);

        switch (dir) {
            case NORTH:
                canGoTo.put(Direction.NORTH, true);
                canGoTo.put(Direction.WEST, true);
                canGoTo.put(Direction.EAST, true);
                break;
            case EAST:
                canGoTo.put(Direction.EAST, true);
                canGoTo.put(Direction.NORTH, true);
                canGoTo.put(Direction.SOUTH, true);
                break;
            case SOUTH:
                canGoTo.put(Direction.SOUTH, true);
                canGoTo.put(Direction.EAST, true);
                canGoTo.put(Direction.WEST, true);
                break;
            case WEST:
                canGoTo.put(Direction.WEST, true);
                canGoTo.put(Direction.SOUTH, true);
                canGoTo.put(Direction.NORTH, true);
                break;
        }
    }

}

