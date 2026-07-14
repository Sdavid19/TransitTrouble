package com.transit_trouble.models.utils;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    public Direction rotateClockwise() {
        return switch (this) {
            case NORTH -> EAST;
            case EAST  -> SOUTH;
            case SOUTH -> WEST;
            case WEST  -> NORTH;
        };
    }

    public Direction rotateCounterClockwise() {
        return switch (this) {
            case NORTH -> WEST;
            case WEST  -> SOUTH;
            case SOUTH -> EAST;
            case EAST  -> NORTH;
        };
    }

    public static int directionToDegrees(Direction direction) {
        return switch (direction) {
            case NORTH -> 270;
            case EAST  -> 180;
            case SOUTH -> 90;
            case WEST  -> 0;
        };
    }

    public static int toRotation(Direction direction) {
        return switch (direction) {
            case NORTH -> TiledMapTileLayer.Cell.ROTATE_270;
            case EAST  -> TiledMapTileLayer.Cell.ROTATE_180;
            case SOUTH -> TiledMapTileLayer.Cell.ROTATE_90;
            case WEST  -> TiledMapTileLayer.Cell.ROTATE_0;
        };
    }
    public boolean isOpposite(Direction other) {
        return (this == NORTH && other == SOUTH) ||
                (this == SOUTH && other == NORTH) ||
                (this == EAST && other == WEST) ||
                (this == WEST && other == EAST);
    }

    public Direction opposite() {
        switch (this) {
            case NORTH: return SOUTH;
            case SOUTH: return NORTH;
            case EAST:  return WEST;
            case WEST:  return EAST;
            default:    return null; // safety
        }
    }
}
