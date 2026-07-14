package com.transit_trouble.models.facilities;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import java.util.List;

public class SteelMill extends Industry {
    public SteelMill(String id, Coordinate position, List<FacilityTile> tiles) {
        super(
                id,
                position,
                2,
                2,
                tiles,
                CargoType.STEEL,
                List.of( CargoType.IRON_ORE, CargoType.COAL)
        );
        this.storedInput.put(CargoType.IRON_ORE, 30);
        this.storedInput.put(CargoType.COAL, 30);
    }
}
