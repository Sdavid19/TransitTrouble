package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;

import java.util.List;

public class Forestry extends Industry {
    public Forestry(String id, Coordinate position, List<FacilityTile> tiles) {
        super(
                id,
                position,
                2, // width
                2, // height
                tiles,
                CargoType.WOOD,
                List.of()
        );
    }
}
