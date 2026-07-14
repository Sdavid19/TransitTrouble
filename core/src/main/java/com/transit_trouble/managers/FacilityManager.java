package com.transit_trouble.managers;

import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.facilities.Industry;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.roadobject.Stop;

import java.util.ArrayList;
import java.util.List;

/**
 * Manager class responsible for handling all facilities (towns and industries) on the map.
 */
public class FacilityManager {

    /** The list of facilities managed by this manager. */
    private List<Facility> facilities;

    public Facility getFacilityByTile(FacilityTile facilityTile) {
        if (facilityTile == null) return null;

        return facilities.stream()
                .filter(f -> f.getOccupiedTiles() != null)
                .filter(f -> f.getOccupiedTiles().contains(facilityTile))
                .findFirst()
                .orElse(null);
    }
    /**
     * Constructs a new {@code FacilityManager}.
     *
     * @param name The name of the manager.
     */
    public FacilityManager(String name) {
        this.facilities = new ArrayList<>();
    }

    /**
     * Updates the logic and state of all managed facilities (e.g., production cycles).
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void update(float deltaTime) {
        for (Facility facility : facilities) {
            if (facility instanceof Industry) {
                Industry industry = (Industry) facility;
                industry.processCargo(deltaTime);
                industry.updateProductivity(deltaTime);
            } else if(facility instanceof Town town){
                town.generatePassengers(deltaTime);
            }

        }
    }

    /**
     * Finds and returns the specific industry associated with a given stop.
     *
     * @param stop The stop to search for.
     * @return The {@link Industry} linked to the stop, or {@code null} if not found.
     */
    public Industry getIndustryByStop(Stop stop) {
        if (stop == null) return null;

        for (Facility facility : facilities) {
            if (facility instanceof Industry) {
                Industry industry = (Industry) facility;
                if (stop.equals(industry.getStop())) {
                    return industry;
                }
            }
        }
        return null;
    }

    public void addFacility(Facility facility) {
        if (facility != null) {
            facilities.add(facility);
        }
    }

}
