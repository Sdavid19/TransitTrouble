package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;

public class FullIntersectionRoadTile extends IntersectionRoadTile{

    public FullIntersectionRoadTile(int x, int y){
        super(x,y);

        canGoTo.put(Direction.NORTH, true);
        canGoTo.put(Direction.SOUTH, true);
        canGoTo.put(Direction.EAST, true);
        canGoTo.put(Direction.WEST, true);
    }
}
