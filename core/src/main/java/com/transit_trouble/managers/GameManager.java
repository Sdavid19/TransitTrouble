package com.transit_trouble.managers;

/**
 * The central manager class of the game.
 * Acts as a facade/container that initializes, holds, and coordinates all other sub-managers
 * (Shop, Economy, Road, Nature, Facility, Vehicle, etc.).
 */
public class GameManager {

    public enum MapType {
        MAP1, MAP2, MAP3
    }

    public MapType selectedMap = MapType.MAP1;

    public ShopManager shop;
    public EconomyManager economyManager;
    public RoadManager roadManager;
    public NatureManager natureManager;
    public Player player;
    public MapManager mapManager;
    public FacilityManager facilityManager;
    public VehicleManager vehicleManager;

    private float timeMultiplier;

    /**
     * Constructs the GameManager and initializes all game subsystems.
     */
    public GameManager(){
        // managers
        shop = new ShopManager();
        economyManager = new EconomyManager(this);
        player = new Player("Name");
        mapManager = new MapManager();
        natureManager = new NatureManager(mapManager);
        facilityManager = new FacilityManager("MainFacilityManager");
        vehicleManager = new VehicleManager("MainVehicleManager", this);
        roadManager = new RoadManager(vehicleManager);

        // default time multiplier
        timeMultiplier = 1f;
    }

    /**
     * Sets the time multiplier to speed up, slow down, or pause the game.
     * * @param newTime The new time multiplier (e.g., 0f for pause, 1f for normal, 2f for fast).
     */
    public void setTimeMultiplier(float newTime){
        this.timeMultiplier = newTime;
    }

    public float getTimeMultiplier() {
        return timeMultiplier;
    }

    /**
     * Updates the game state by delegating the update call to all active sub-managers.
     * Integrates the time multiplier and passes the GameManager reference
     * to the VehicleManager for full model access during loading/unloading.
     *
     * @param delta The time elapsed since the last frame.
     */
    public void update(float delta) {
        float adjustedDelta = delta * timeMultiplier;

        if (vehicleManager != null) {
            vehicleManager.update(adjustedDelta, this);
        }

        if (facilityManager != null) {
            facilityManager.update(adjustedDelta);
        }

        if(natureManager != null){
            natureManager.update(adjustedDelta);
        }

        if(roadManager != null){
            roadManager.update(adjustedDelta);
        }

    }

}