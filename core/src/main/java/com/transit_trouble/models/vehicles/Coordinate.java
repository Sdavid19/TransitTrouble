package com.transit_trouble.models.vehicles;

import java.util.Objects;

/**
 * Represents positions on the grid-based map.
 */
public class Coordinate {

    /** The column index on the map (X axis). */
    private int x;

    /** The row index on the map (Y axis). */
    private int y;

    /**
     * Creates the coordinate object with the specified values.
     *
     * @param x The column index on the map.
     * @param y The row index on the map.
     */
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Determines whether two coordinates are logically equal (represent the same tile).
     *
     * @param other The other coordinate to compare with.
     * @return {@code true} if they represent the same tile, {@code false} otherwise.
     */
    public boolean equals(Coordinate other) {
        if (other == null) return false;
        return this.x == other.x && this.y == other.y;
    }

    /**
     * Calculates the spatial distance between two points using the Pythagorean theorem.
     *
     * @param other The target coordinate to calculate the distance to.
     * @return The distance between the two points as a float.
     */
    public float distanceTo(Coordinate other) {
        if (other == null) return 0f;
        int dx = this.x - other.x;
        int dy = this.y - other.y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Gets the X coordinate.
     * * @return The column index.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate.
     * * @return The row index.
     */
    public int getY() {
        return y;
    }

    // --- Standard Java Object Overrides for safe comparisons in Lists/Maps ---

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Coordinate that = (Coordinate) obj;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
