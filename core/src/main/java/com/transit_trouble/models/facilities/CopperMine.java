package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;


import java.util.List;

public class CopperMine extends Industry {

    public CopperMine(String id, Coordinate position, List<FacilityTile> tiles) {
        super(
                id,
                position,
                2,
                2,
                tiles,
                CargoType.COPPER,
                List.of()
        );
    }
}
