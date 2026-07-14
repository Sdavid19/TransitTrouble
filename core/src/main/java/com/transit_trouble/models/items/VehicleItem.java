package com.transit_trouble.models.items;

import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.VehicleType;

/**
 * Represents a purchasable vehicle item in the shop.
 * Stores the specific vehicle type, the cargo it can transport, and its display icon.
 */
public class VehicleItem extends Item {
    private VehicleType vehicleType;
    private CargoType cargoType;
    private int iconId;

    /**
     * Constructs a new VehicleItem.
     *
     * @param price       The cost to purchase the vehicle.
     * @param name        The display name of the vehicle.
     * @param vehicleType The specific type of the vehicle.
     * @param cargoType   The type of cargo the vehicle transports.
     * @param iconId      The texture ID used for displaying the item in the toolbox.
     */
    public VehicleItem(int price, String name, VehicleType vehicleType, CargoType cargoType, int iconId) {
        super(price, name, ItemType.VEHICLE);
        this.vehicleType = vehicleType;
        this.cargoType = cargoType;
        this.iconId = iconId;
    }

    /**
     * Gets the specific vehicle type associated with this item.
     *
     * @return The vehicle type.
     */
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    /**
     * Gets the cargo type this vehicle can transport.
     *
     * @return The cargo type.
     */
    public CargoType getCargoType() {
        return cargoType;
    }

    /**
     * Gets the icon texture ID used in the UI toolbox.
     *
     * @return The icon ID.
     */
    public int getIconId() {
        return iconId;
    }
}