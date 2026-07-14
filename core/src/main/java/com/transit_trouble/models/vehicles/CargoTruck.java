package com.transit_trouble.models.vehicles;

/**
 * Abstract base class for vehicles transporting industrial raw materials and products.
 * Inherits from the {@link Vehicle} class.
 */
public abstract class CargoTruck extends Vehicle {

    /**
     * Constructs a new {@code CargoTruck}.
     *
     * @param id The unique identifier for this cargo truck.
     */
    public CargoTruck(String id) {
        super(id);
    }
}
