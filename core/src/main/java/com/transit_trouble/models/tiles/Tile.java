package com.transit_trouble.models.tiles;

import java.awt.*;

public abstract class Tile {
    protected Point coordinate;

    public Tile(int x, int y){
        this.coordinate = new Point(x, y);
    }

    public Point getCoordinate(){
        return this.coordinate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Tile tile = (Tile) o;

        return coordinate.equals(tile.coordinate);
    }

    @Override
    public int hashCode() {
        return coordinate.hashCode();
    }
}
