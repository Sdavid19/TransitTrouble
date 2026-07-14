package com.transit_trouble.models.facilities.types;


import java.util.Set;

public class TownType {

    private static final Set<Integer> TOWN_IDS = Set.of(53);

    public static boolean isTownTile(int id) {
        return TOWN_IDS.contains(id);
    }
}
