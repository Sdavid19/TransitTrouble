package com.transit_trouble.controllers;

import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.items.BridgeItem;
import com.transit_trouble.models.items.Item;
import com.transit_trouble.models.items.RoadItem;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    /** List of stops selected for the current vehicle's route planning. */
    private final ArrayList<Stop> currentRoute = new ArrayList<>();

    /** Boolean flag tracking if the controller is currently in route definition mode. */
    private boolean definingRoute = false;


    //Selected items/entities
    private Item selectedItem;
    private Vehicle selectedVehicle;
    private Facility selectedFacility;

    //getters
    public Vehicle getSelectedVehicle(){
        return this.selectedVehicle;
    }
    public Facility getSelectedFacility(){
        return this.selectedFacility;
    }
    public Item getSelectedItem(){
        return this.selectedItem;
    }
    public boolean isDefiningRoute() {return this.definingRoute;}
    public List<Stop> getCurrentRoute() {return  this.currentRoute;}

    //setters
    public void emptySelectedItem(){
        this.selectedItem = null;
    }

    public void setDefiningRoute(boolean newValue){
        this.definingRoute = newValue;
    }

    public void clearCurrentRoute(){
        this.currentRoute.clear();
    }

    public void addToCurrentRoute(Stop stop){
        this.currentRoute.add(stop);
    }

    public void setSelectedFacility(Facility f){
        this.selectedFacility = f;
    }

    public void setSelectedItem(Item item){
        this.selectedItem = item;
    }

    public void setSelectedVehicle(Vehicle v){
        this.selectedVehicle = v;
    }

    /**
     * Kiválasztott elem irányának beállítása
     *
     * @param toRight Jobbra forgatva változzon-e az iránya
     */
    public void changeActiveRoadItemDirection(boolean toRight){
        if (selectedItem == null) return;

        if (selectedItem instanceof RoadItem r) {
            r.setDir(toRight ? r.getDir().rotateClockwise()
                    : r.getDir().rotateCounterClockwise());
        } else if (selectedItem instanceof BridgeItem b) {
            b.setDir(toRight ? b.getDir().rotateClockwise()
                    : b.getDir().rotateCounterClockwise());
        }
    }


}
