package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;

import java.util.HashMap;
import java.util.List;

public class PaperMill extends Industry {
    public PaperMill(String id, Coordinate position, List<FacilityTile> tiles) {
        super(
                id,
                position,
                2,
                2,
                tiles,
                CargoType.PAPER,
                List.of( CargoType.WOOD)
        );
        this.storedInput = new HashMap<>();
        this.storedInput.put(CargoType.WOOD, 50);
    }
}
