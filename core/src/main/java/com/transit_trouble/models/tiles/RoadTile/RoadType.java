package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.utils.Direction;

public enum RoadType {
    STRAIGHT {
        public RoadTile create(int x, int y, Direction dir) {
            return new StraightRoadTile(x, y, dir);
        }
    },
    CORNER {
        public RoadTile create(int x, int y, Direction dir) {
            return new CornerRoadTile(x, y, dir);
        }
    },
    INTERSECTION {
        public RoadTile create(int x, int y, Direction dir) {
            return new PartIntersectionRoadTile(x, y, dir);
        }
    },
    FULL_INTERSECTION {
        public RoadTile create(int x, int y, Direction dir) {
            return new FullIntersectionRoadTile(x, y);
        }
    };

    public abstract RoadTile create(int x, int y, Direction dir);
}
