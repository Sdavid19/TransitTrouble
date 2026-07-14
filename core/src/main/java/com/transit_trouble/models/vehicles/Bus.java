package com.transit_trouble.models.vehicles;

/**
 * Abstract base class for vehicles specialized in transporting passengers.
 * Inherits from the {@link Vehicle} class.
 */
public abstract class Bus extends Vehicle {

    /**
     * Constructs a new {@code Bus}.
     *
     * @param id The unique identifier for this bus.
     */
    public Bus(String id) {
        super(id);
        this.cargoType = CargoType.PASSENGERS;
    }
}
