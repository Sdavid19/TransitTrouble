package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;
import java.util.List;

/**
 * Abstract base class representing a fixed facility (town or industry) on the map.
 */
public abstract class Facility {

    /** Unique identifier for saving and loading the game state. */
    protected String id;

    /** The top-left coordinate of the facility on the grid. */
    protected Coordinate position;

    /** The width of the facility in tiles. */
    protected int width;

    /** The height of the facility in tiles. */
    protected int height;

    /** The list of tiles that this facility physically covers on the map. */
    protected List<FacilityTile> occupiedTiles;

    protected Facility(String id, Coordinate position, int width, int height, List<FacilityTile> occupiedTiles) {
        this.id = id;
        this.position = position;
        this.width = width;
        this.height = height;
        this.occupiedTiles = List.copyOf(occupiedTiles);
    }

    /**
     * Returns the starting coordinate of the facility.
     *
     * @return The top-left {@link Coordinate}.
     */
    public Coordinate getPosition() {
        return this.position;
    }

    public List<FacilityTile> getOccupiedTiles(){
        return this.occupiedTiles;
    }
}
