package com.transit_trouble.controllers.listeners;

import com.transit_trouble.models.vehicles.CargoType;

public interface VehicleActivityListener {
    void onCargoUnloaded(int unloaded, CargoType cargoType, int payment);
    void onCargoLoaded(int loaded, CargoType cargoType);
}
