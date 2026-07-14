package com.transit_trouble.models.facilities;

import com.transit_trouble.models.vehicles.Coordinate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public enum IndustryType {

    PAPER_MILL(Set.of(3, 4, 11, 12)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new PaperMill("PaperMill_" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    },
    FORESTRY(Set.of(23, 24, 31, 32)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new Forestry("Forestry_" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    },
    COAL_MINE(Set.of(19, 20, 27, 28)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new CoalMine("CoalMine" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    },
    STEEL_MILL(Set.of(1, 2, 9, 10)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new SteelMill("SteelMill_" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    },
    IRON_MINE(Set.of(5, 6, 13, 14)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new IronMine("IronMine_" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    },
    COPPER_MINE(Set.of(17, 18, 25, 26)) {
        @Override
        public Industry create(Coordinate pos, List<FacilityTile> tiles) {
            return new CopperMine("CopperMine_" + pos.getX() + "_" + pos.getY(), pos, tiles);
        }
    };


    private final Set<Integer> tileIds;

    IndustryType(Set<Integer> tileIds) {
        this.tileIds = tileIds;
    }

    public abstract Industry create(Coordinate pos, List<FacilityTile> tiles);

    public Set<Integer> getTileIds() {
        return tileIds;
    }

    private static final Map<Integer, IndustryType> lookup = new HashMap<>();

    static {
        for (IndustryType type : values()) {
            for (int id : type.tileIds) {
                lookup.put(id, type);
            }
        }
    }

    public static IndustryType fromId(int id) {
        return lookup.get(id);
    }
}