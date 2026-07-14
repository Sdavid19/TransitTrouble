package com.transit_trouble.models.tiles.RoadTile;

import com.transit_trouble.models.roadobject.TrafficLight;

public class IntersectionRoadTile extends  RoadTile{

    private TrafficLight trafficLight;

    public IntersectionRoadTile(int x, int y) {
        super(x, y);
    }

    public TrafficLight getTrafficLight() {
        return trafficLight;
    }

    public void setTrafficLight(TrafficLight trafficLight) {
        this.trafficLight = trafficLight;
    }

    public void removeTrafficLight() {
        this.trafficLight = null;
    }

}
