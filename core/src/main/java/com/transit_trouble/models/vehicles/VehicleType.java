package com.transit_trouble.models.vehicles;

/**
 * Defines the available types of vehicles that can be purchased and managed in the game.
 */
public enum VehicleType {
    /** Represents a small passenger minibus. */
    MINIBUS,

    /** Represents a standard city bus. */
    CITYBUS,

    /** Represents a light truck for transporting wood. */
    LIGHT_LOG_TRUCK,

    /** Represents a heavy truck for transporting wood. */
    HEAVY_LOG_TRUCK,

    /** Represents a basic dump truck for bulk materials like coal and iron ore. */
    BASIC_DUMP_TRUCK,

    /** Represents a heavy dump truck for bulk materials. */
    HEAVY_DUMP_TRUCK,

    /** Represents a standard flatbed truck for finished products. */
    STANDARD_FLATBED_TRUCK,

    /** Represents an armored flatbed truck for high-value products. */
    ARMORED_FLATBED_TRUCK
}
