package com.transit_trouble.controllers.listeners;

import com.transit_trouble.models.roadobject.TrafficLight;
import com.transit_trouble.models.tiles.RoadTile.IntersectionRoadTile;

public interface TrafficLightDialogListener {
    void onOpenDialog(IntersectionRoadTile tile, TrafficLight light);
}
