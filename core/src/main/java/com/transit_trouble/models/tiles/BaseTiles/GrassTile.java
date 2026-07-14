package com.transit_trouble.models.tiles.BaseTiles;

import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.tiles.ForestTile;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.tiles.Tile;

public class GrassTile extends Tile {
    private RoadTile roadTile;
    private ForestTile forestTile;
    private FacilityTile facilityTile;
    private Stop stop;

    public GrassTile(int x, int y) {
        super(x, y);
    }

    public RoadTile getRoadTile() {
        return roadTile;
    }

    public ForestTile getForestTile() {return forestTile;}

    public Stop getStop() {return stop;}

    public FacilityTile getFacilityTile() {return this.facilityTile;}

    /**
     * Checks whether the grass tile is completely empty and free of any objects.
     * A tile is considered empty only if it does not contain a road, a forest,
     * a facility, AND a stop. This prevents nature (like expanding forests)
     * from randomly spawning on player-placed objects such as bus stops.
     *
     * @return {@code true} if the tile is fully empty, {@code false} otherwise.
     */
    public boolean isEmpty(){
        return this.roadTile == null && this.forestTile == null && this.facilityTile == null && this.stop == null;
    }

    public void addRoad(RoadTile roadTile) {
        this.roadTile = roadTile;
    }

    public void addStop(Stop stop) {
        this.stop = stop;
    }

    public void addFacilityTile(FacilityTile facilityTile) {
        this.facilityTile = facilityTile;
    }

    public void growForest(ForestTile forestTile) {
        this.forestTile = forestTile;
    }

    public boolean canPlaceOn(){
        return this.facilityTile == null && this.roadTile == null;
    }

    public void cutForest() {
        this.forestTile = null;
    }

    public void removeRoad() {
        this.roadTile = null;
    }

    public void removeStop(){
        this.stop = null;
    }

}