package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;

/**
 * Temporary stub representing a tile on the map that is currently occupied by a facility.
 * Will be replaced when the actual Tile hierarchy is implemented.
 */
public class FacilityTile {

    private final Coordinate coordinate;
    private Facility facility;

    public FacilityTile(int x, int y) {
        this.coordinate = new Coordinate(x, y);
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public Facility getFacility() {
        return facility;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
    }
}
