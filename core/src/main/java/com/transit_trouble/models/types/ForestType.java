package com.transit_trouble.models.types;

import java.util.Arrays;

public enum ForestType {

    SMALL(71, 1),
    MEDIUM(69, 2),
    LARGE(67, 3),
    XL(81, 4);

    private final int id;
    private final int treeCount;

    ForestType(int id, int treeCount) {
        this.id = id;
        this.treeCount = treeCount;
    }

    public int getTreeCount() {
        return treeCount;
    }

    public static ForestType fromId(int id) {
        return Arrays.stream(values())
                .filter(f -> f.id == id)
                .findFirst()
                .orElse(null);
    }

    public static boolean isForest(int id) {
        return fromId(id) != null;
    }
}
