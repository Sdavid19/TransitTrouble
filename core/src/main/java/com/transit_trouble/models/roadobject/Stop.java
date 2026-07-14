package com.transit_trouble.models.roadobject;

import com.transit_trouble.models.vehicles.Coordinate;

/**
 * TODO: TEMPORARY STUB CLASS
 * This is a temporary functional stub to allow VehicleManager and Industry to compile.
 * It should be replaced or merged when the actual Tile/Stop hierarchy is implemented.
 *
 * Represents a designated stop on a vehicle's route.
 * A stop contains a specific location on the map and an optional name.
 */
public class Stop {

    /** The name of the stop (e.g., "Central Station"). */
    private String name;

    /** The exact position of the stop on the grid map. */
    private Coordinate position;

    /**
     * The coordinate of the road tile adjacent to this stop.
     * Vehicles travel along roads, not on the stop tile itself, so this
     * coordinate is used as the actual navigation target when building routes.
     * May be {@code null} if no adjacent road was found at placement time.
     */
    private Coordinate roadCoordinate;

    /**
     * Constructs a new {@code Stop} with the given name and position.
     *
     * @param name     The name of the stop.
     * @param position The coordinate of the stop on the map.
     */
    public Stop(String name, Coordinate position) {
        this.name = name;
        this.position = position;
    }

    /**
     * Gets the X coordinate of the stop tile itself.
     *
     * @return The column index on the map.
     */
    public int getX() {
        return position != null ? position.getX() : 0;
    }

    /**
     * Gets the Y coordinate of the stop tile itself.
     *
     * @return The row index on the map.
     */
    public int getY() {
        return position != null ? position.getY() : 0;
    }

    /**
     * Gets the name of the stop.
     *
     * @return The name string.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the coordinate of the road tile that is directly adjacent to this stop.
     * Called by {@code RoadManager} at placement time so vehicles know which
     * road tile to navigate to instead of the stop tile itself.
     *
     * @param roadCoordinate The coordinate of the neighbouring road tile.
     */
    public void setRoadCoordinate(Coordinate roadCoordinate) {
        this.roadCoordinate = roadCoordinate;
    }

    /**
     * Returns the coordinate of the road tile adjacent to this stop.
     * If no road coordinate was set (e.g. legacy data), falls back to the
     * stop's own position so existing behaviour is not broken.
     *
     * @return The road-aligned {@link Coordinate}, never {@code null}.
     */
    public Coordinate getRoadCoordinate() {
        return roadCoordinate != null ? roadCoordinate : position;
    }
}