package com.transit_trouble.managers;

import com.transit_trouble.models.items.*;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.tiles.RoadObjectType;
import com.transit_trouble.models.tiles.RoadTile.RoadType;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.VehicleType;
import java.awt.*;
import java.util.ArrayList;

/**
 * Responsible for handling in-game purchases.
 * Maintains the catalog of available items (roads, bridges, vehicles, objects)
 * and manages the shop data structure.
 */
public class ShopManager {

    /**
     * The list of items available in the shop, including roads, bridges, and vehicles.
     */
    private final ArrayList<Item> items;

    /**
     * Initializes the shop manager and populates the catalog with all purchasable items.
     */
    public ShopManager(){

        items = new ArrayList<>();
        items.add(new RoadItem(10, "Egyenes", ItemType.ROAD, RoadType.STRAIGHT, 195));
        items.add(new RoadItem(10, "Kanyar", ItemType.ROAD, RoadType.CORNER, 197));
        items.add(new RoadItem(12, "Keresztezodes", ItemType.ROAD, RoadType.INTERSECTION, 199));
        items.add(new RoadItem(15, "Full Keresztezodes", ItemType.ROAD, RoadType.FULL_INTERSECTION, 202));

        items.add(new BridgeItem(12, "Alap hid", ItemType.BRIDGE, BridgeType.WOODEN, 203));
        items.add(new BridgeItem(16, "Menobb hid", ItemType.BRIDGE, BridgeType.STONE, 201));
        items.add(new BridgeItem(20 ,"Legmenobb hid", ItemType.BRIDGE, BridgeType.STEEL_SUSPENSION, 200));

        items.add(new RoadObjectItem(5 ,"Megallo", ItemType.ROAD_OBJECT, RoadObjectType.STOP, 214));
        items.add(new RoadObjectItem(20 ,"Jelzolampa", ItemType.ROAD_OBJECT, RoadObjectType.TRAFFIC_LIGHT, 215));

        items.add(new DeleteItem(20 ,"Delete", ItemType.ROAD_OBJECT, 0));

        items.add(new VehicleItem(110, "Kisbusz", VehicleType.MINIBUS, CargoType.PASSENGERS, 1000));
        items.add(new VehicleItem(130, "Varosi busz", VehicleType.CITYBUS, CargoType.PASSENGERS, 1001));
        items.add(new VehicleItem(170, "Konnyu ronkszallito", VehicleType.LIGHT_LOG_TRUCK, CargoType.PAPER, 1002));
        items.add(new VehicleItem(190, "Alap billenos", VehicleType.BASIC_DUMP_TRUCK, CargoType.WOOD, 1003));
        items.add(new VehicleItem(210, "Normal platos", VehicleType.STANDARD_FLATBED_TRUCK, CargoType.COAL, 1004));
        items.add(new VehicleItem(250, "Nehez ronkszallito", VehicleType.HEAVY_LOG_TRUCK, CargoType.COPPER, 1005));
        items.add(new VehicleItem(275, "Nehez billenoplatos", VehicleType.HEAVY_DUMP_TRUCK, CargoType.IRON_ORE, 1006));
        items.add(new VehicleItem(300, "Megerositett platos", VehicleType.ARMORED_FLATBED_TRUCK, CargoType.STEEL, 1007));
    }

    /**
     * Gets the list of all available items in the shop.
     *
     * @return An ArrayList containing all purchasable items.
     */
    public ArrayList<Item> getItems(){
        return this.items;
    }

}