package com.transit_trouble.models.items;

public enum DeleteResult {
    NONE(-1),
    ROAD(1),
    TRAFFIC_LIGHT(2),
    STOP(1),
    BRIDGE(1);

    private int layerId;

    DeleteResult(int layerId){
        this.layerId = layerId;
    }

    public int getLayerId(){
        return layerId;
    }
}