package com.transit_trouble.controllers;

import com.transit_trouble.controllers.listeners.*;
import com.transit_trouble.managers.GameManager;
import com.transit_trouble.managers.Player;
import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.FacilityTile;
import com.transit_trouble.models.items.*;
import com.transit_trouble.models.roadobject.TrafficLight;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.ForestTile;
import com.transit_trouble.models.tiles.RoadTile.IntersectionRoadTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.CargoType;
import com.transit_trouble.models.vehicles.Coordinate;
import com.transit_trouble.models.roadobject.Stop;
import com.transit_trouble.models.vehicles.Vehicle;
import com.transit_trouble.screens.game.InformationBox;
import com.transit_trouble.screens.game.TileMap;
import com.transit_trouble.screens.game.Toolbox;
import com.transit_trouble.screens.game.TrafficLightDialog;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

/**
 * A jatek fo controllere.
 * A GameManager es a UI elemek kozott kozvetit.
 */
public class GameController implements NatureListener, StatusTextListener, TrafficLightDialogListener, VehicleActivityListener {
    //managers
    public GameManager gm;

    //view references
    public Toolbox toolBox;
    public InformationBox infoBox;
    public TrafficLightDialog trafficLightDialog;
    public TileMap tileMap;

    //game state
    public GameState state;

    public GameController(GameManager gm) {
        this.gm = gm;
        this.state = new GameState();
    }

    public Vehicle getSelectedVehicle(){
        return  this.state.getSelectedVehicle();
    }

    public List<Vehicle> getVehicles(){
        return this.gm.vehicleManager.getVehicles();
    }

    @Override
    public void onTreeGrown(int x, int y, int count) {
        if (tileMap == null) return;
        tileMap.setTreeAt(x, y, count);
    }

    public void setViews(Toolbox toolbox, InformationBox infoBox, TileMap tileMap, TrafficLightDialog trafficLightDialog) {
        this.infoBox = infoBox;
        this.toolBox = toolbox;
        this.tileMap = tileMap;
        this.trafficLightDialog = trafficLightDialog;
    }

    @Override
    public void showMessage(String text) {
        if (infoBox != null) {
            infoBox.setStatusText(text);
        }
    }

    public Player getPlayer() {
        return this.gm.player;
    }

    public ArrayList<Item> getAllItemsFromShop() {
        return this.gm.shop.getItems();
    }

    public Item getSelectedItemFromShop() {
        return this.state.getSelectedItem();
    }

    public void deselectItem() {
        if (this.state.getSelectedItem() != null) {
            this.state.emptySelectedItem();

            this.state.setDefiningRoute(false);
            this.state.clearCurrentRoute();

            if (toolBox != null) {
                toolBox.refresh();
            }
        }
    }

    public void buyItem(Item item) {
        if (this.gm.economyManager.hasEnoughBalance(item.getPrice())) {
            this.state.setSelectedItem(item);

            if (toolBox != null) {
                toolBox.setSelectedItem(item);
            }

            if (item instanceof VehicleItem) {
                this.state.setDefiningRoute(true);
                this.state.clearCurrentRoute();
                showMessage("Select stops for " + item.getName() +"! (Done: ENTER, Cancel: ESC)");
            } else {
                this.state.setDefiningRoute(false);
                showMessage("Item selected for purchase: " + item.getName());
            }
        } else {
            showMessage("You don't have enough money to buy this");
        }
    }

    private void handleFacilitySelection(GrassTile g) {
        FacilityTile clicked = g.getFacilityTile();

        Facility current = this.state.getSelectedFacility();
        Facility selected = this.gm.facilityManager.getFacilityByTile(clicked);

        if (clicked == null) return;

        if (selected.equals(current)) {
            this.state.setSelectedFacility(null);
            this.infoBox.showFacilityInfo(null);
        } else {
            this.state.setSelectedVehicle(null);
            Facility f = this.gm.facilityManager.getFacilityByTile(clicked);
            this.state.setSelectedFacility(f);
            this.infoBox.showFacilityInfo(selected);
        }
    }

    /**
     * Handles user clicks on the map grid.
     * Prevents out-of-bounds errors by checking if the clicked coordinates are within the map's limits.
     * If valid, it manages facility selection, route definition for vehicles, or item placement.
     *
     * @param x The X coordinate of the clicked tile.
     * @param y The Y coordinate of the clicked tile.
     */
    public void handleMapClick(int x, int y) {
        // BUGFIX: Prevent OutOfBounds exception when clicking outside the map area
        if (x < 0 || y < 0 || x >= this.gm.mapManager.getWidth() || y >= this.gm.mapManager.getHeight()) {
            return;
        }

        Tile baseTile = this.gm.mapManager.getTile(x,y,0);

        if(baseTile instanceof GrassTile g && g.getFacilityTile() != null){
            this.handleFacilitySelection(g);
            return;
        }

        Item item = this.state.getSelectedItem();
        if (item == null) return;

        if (this.state.isDefiningRoute() && item instanceof VehicleItem) {
            Stop stop = gm.roadManager.getStopAt(x, y);
            if (stop != null) {
                this.state.addToCurrentRoute(stop);
                showMessage("Stop added! Total stops: " + this.state.getCurrentRoute().size() + ". (Press ENTER to finish)");
            } else {
                showMessage("This tile is not a valid stop!");
            }
        } else if (item instanceof PlaceableItem) {
            finalizeBuyItem(x, y);
        }
    }

    public void finalizeVehiclePurchase() {
        Item item = this.state.getSelectedItem();
        if (this.state.isDefiningRoute() && item instanceof VehicleItem vItem) {
            if (this.state.getCurrentRoute().size() < 2) {
                showMessage("You must select at least 2 stops!");
                return;
            }

            if (!this.gm.economyManager.hasEnoughBalance(vItem.getPrice())) {
                showMessage("Insufficient funds to finish purchase!");
                deselectItem();
                return;
            }

            this.gm.economyManager.removeFromBalance(vItem.getPrice());
            infoBox.updateBalance(this.getPlayer().getBalance());

            ArrayList<Stop> roadAlignedRoute = new ArrayList<>();
            List<Coordinate> targetStopCoords = new ArrayList<>();

            // Build the specific targets required for the vehicle to stop and load/unload
            for (Stop stop : this.state.getCurrentRoute()) {
                Coordinate roadCoord = stop.getRoadCoordinate();
                roadAlignedRoute.add(new Stop(stop.getName(), roadCoord));
                targetStopCoords.add(roadCoord);
            }

            var route = this.gm.roadManager.getRouteBetween(roadAlignedRoute);

            if(route == null){
                showMessage("No route between given stops!");
                return;
            }

            /**
             * Converts the continuous List of RoadTiles into a List of Coordinates.
             * This full path is necessary for the vehicle to navigate the road properly
             * instead of driving in a straight line through the grass.
             */
            List<Coordinate> fullRouteCoords = new ArrayList<>();
            for (var tile : route) {
                fullRouteCoords.add(new Coordinate(tile.getCoordinate().x, tile.getCoordinate().y));
            }

            Stop startStop = roadAlignedRoute.get(0);

            /**
             * Passes the full continuous path (fullRouteCoords) and the selected
             * intermediate stops (targetStopCoords) to the VehicleManager.
             */
            gm.vehicleManager.addVehicle(
                    startStop.getX(),
                    startStop.getY(),
                    vItem.getVehicleType(),
                    fullRouteCoords,
                    vItem.getCargoType(),
                    targetStopCoords
            );

            showMessage("Vehicle deployed successfully!");

            this.state.emptySelectedItem();
            this.state.setDefiningRoute(false);
            this.state.clearCurrentRoute();

            this.toolBox.setSelectedItem(null);
        }
    }

    public void setVehicleForSell(Vehicle vehicle) {
        if (this.state.getSelectedVehicle() == vehicle) {
            this.state.setSelectedVehicle(null);
            this.infoBox.showVehicleInfo(null);
        } else {
            this.state.setSelectedVehicle(vehicle);
            this.state.setSelectedFacility(null);
            this.infoBox.showVehicleInfo(vehicle);
        }
    }

    public Facility getSelectedFacility(){
        return  this.state.getSelectedFacility();
    }

    public void sellVehicle(Vehicle vehicle) {
        this.gm.vehicleManager.removeVehicle(vehicle);
        this.gm.economyManager.addToBalance(20);
        this.infoBox.updateBalance(this.getPlayer().getBalance());

        if (this.state.getSelectedVehicle() == vehicle) {
            this.state.setSelectedVehicle(null);
        }
    }

    public void openTrafficLightDialog(EnumMap<Direction, Boolean> canGoTo){
        this.trafficLightDialog.open(canGoTo);
    }

    public void finalizeBuyItem(int x, int y) {
        Item item = this.state.getSelectedItem();
        Tile baseTile = this.gm.mapManager.getTile(x, y, 0);

        if (!this.gm.economyManager.hasEnoughBalance(item.getPrice())) {
            showMessage("You don't have enough money to buy this");
            return;
        }

        int amount = 0;

        if(item instanceof PlaceableRoadItem placeable){
            amount = this.placeItem(placeable, baseTile);
        } else if(item instanceof DeleteItem deleteItem){
            amount = this.deleteItem(deleteItem, baseTile);
        }

        this.gm.economyManager.removeFromBalance(amount);
        infoBox.updateBalance(this.getPlayer().getBalance());
    }

    public int deleteItem(DeleteItem deleteItem, Tile baseTile){
        DeleteResult result = deleteItem.delete(baseTile, this.gm.roadManager);
        if(result.getLayerId() == -1) return 0;

        tileMap.setTileAt(baseTile.getCoordinate().x, baseTile.getCoordinate().y, deleteItem.getTileId(), result.getLayerId(), Direction.NORTH);
        return deleteItem.getPrice();
    }

    public int placeItem(PlaceableRoadItem placeable, Tile baseTile){
        Direction dir = placeable.getPlacementDirection();
        boolean success = placeable.place(baseTile, dir, this.gm.roadManager);
        if (!success) return 0;

        tileMap.setTileAt(baseTile.getCoordinate().x, baseTile.getCoordinate().y, placeable.getTileId(), placeable.getLayer(), dir);

        int amount = placeable.getPrice();

        if (baseTile instanceof GrassTile g) {
            ForestTile f = g.getForestTile();
            if (f != null) {
                amount += f.getTreeCount() * 5;
                g.cutForest();
                this.gm.natureManager.removeForestTile(f);
            }
        }

        return amount;
    }

    public void setTimeMultiplier(float newTime) {
        this.gm.setTimeMultiplier(newTime);
        showMessage("Time set to: " + newTime);
    }

    public void changeRoadItemDirection(boolean changeRight) {
        if (this.state.getSelectedItem() == null) return;
        this.state.changeActiveRoadItemDirection(changeRight);
    }

    @Override
    public void onOpenDialog(IntersectionRoadTile tile, TrafficLight light) {
        trafficLightDialog.open(tile.getCanGoTo());

        trafficLightDialog.setOnSubmitListener(directionMap -> {
            applyTrafficLightSettings(light, directionMap);
        });
    }


    private void applyTrafficLightSettings(TrafficLight light, EnumMap<Direction, Integer> directionMap){
        directionMap.forEach((dir, value) -> {
            int enabled = value != null ? value : 0;

            if (enabled > 0) {
                light.addDuration(dir, enabled);
            }
        });
    }

    @Override
    public void onCargoUnloaded(int unloaded, CargoType cargoType, int payment) {
        infoBox.updateBalance(gm.player.getBalance());
        showMessage("Delivered " + unloaded + " " + cargoType + "! Earned: $" + payment);
    }

    @Override
    public void onCargoLoaded(int loaded, CargoType cargoType) {
        showMessage("Loaded " + loaded + " " + cargoType);
    }
}