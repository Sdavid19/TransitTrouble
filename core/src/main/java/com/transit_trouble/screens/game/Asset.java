package com.transit_trouble.screens.game;


import java.util.HashMap;
import java.util.Map;

public enum Asset {

    DELETE(0, "items/0.png"),
    STRAIGHT_ROAD(195, "items/195.png"),
    CORNER_ROAD(197, "items/197.png"),
    INTERSECTION_ROAD(199, "items/199.png"),
    FULL_INTERSECTION_ROAD(202, "items/202.png"),
    BRIDGE_1(200, "items/200.png"),
    BRIDGE_2(201, "items/201.png"),
    BRIDGE_3(203, "items/203.png"),
    STOP(214, "items/214.png"),
    TRAFFIC_LIGHT(215, "items/215.png"),
    MINI_BUS(1000, "items/1000.png"),
    CITY_BUS(1001, "items/1001.png"),
    LIGHT_LOG_TRUCK(1002, "items/1002.png"),
    BASIC_DUMP_TRUCK(1003, "items/1003.png"),
    STANDARD_FLATBED_TRUCK(1004, "items/1004.png"),
    HEAVY_LOG_TRUCK(1005, "items/1005.png"),
    HEAVY_DUMP_TRUCK(1006, "items/1006.png"),
    ARMORED_FLATBED_TRUCK(1007, "items/1007.png"),


    LOGO(-1, "libgdx.png"),
    SELECTION(-2, "utils/selection.png");

    private final int id;
    private final String path;

    private static final Map<Integer, Asset> BY_ID = new HashMap<>();

    static {
        for (Asset asset : values()) {
            BY_ID.put(asset.id, asset);
        }
    }

    Asset(int id, String path) {
        this.id = id;
        this.path = path;
    }

    public int getId() {
        return id;
    }

    public String getPath() {
        return path;
    }

    public static Asset getById(int id) {
        return BY_ID.get(id);
    }
}