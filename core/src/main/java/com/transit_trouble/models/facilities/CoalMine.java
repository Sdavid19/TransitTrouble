package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;

import java.util.List;

public class CoalMine extends Industry {

    public CoalMine(String id, Coordinate position, List<FacilityTile> tiles) {
        super(
                id,
                position,
                2, // width
                2, // height
                tiles,
                CargoType.COAL,
                List.of() // nem fogyaszt semmit
        );
    }
}