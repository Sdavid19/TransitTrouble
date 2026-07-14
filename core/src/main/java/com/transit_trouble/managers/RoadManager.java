package com.transit_trouble.managers;

import com.transit_trouble.controllers.listeners.StatusTextListener;
import com.transit_trouble.controllers.listeners.TrafficLightDialogListener;
import com.transit_trouble.models.bridge.Bridge;
import com.transit_trouble.models.items.DeleteResult;
import com.transit_trouble.models.tiles.BaseTiles.GrassTile;
import com.transit_trouble.models.tiles.BaseTiles.WaterTile;
import com.transit_trouble.models.tiles.Tile;
import com.transit_trouble.models.roadobject.TrafficLight;
import com.transit_trouble.models.tiles.BridgeTile.BridgeType;
import com.transit_trouble.models.tiles.RoadTile.*;
import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.Coordinate;
import com.transit_trouble.models.roadobject.Stop;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the placement, removal, and state of road and bridge tiles across the map.
 * Also handles road objects like Stops and Traffic Lights.
 */
public class RoadManager {
    private final ArrayList<RoadTile> roadTiles;
    private final ArrayList<BridgeTile> bridgeTiles;
    private final ArrayList<Bridge> bridges;
    private final ArrayList<Stop> stopTiles;
    private final ArrayList<TrafficLight> trafficLights;

    private final RouteFinder routeFinder;

    private TrafficLightDialogListener trafficLightDialogListener;
    private StatusTextListener textListener;

    private final VehicleManager vehicleManager;

    public RoadManager(VehicleManager vehicleManager) {
        roadTiles = new ArrayList<>();
        bridgeTiles = new ArrayList<>();
        bridges = new ArrayList<>();
        stopTiles = new ArrayList<>();
        trafficLights = new ArrayList<>();

        this.vehicleManager = vehicleManager;
        this.routeFinder = new RouteFinder(roadTiles, bridgeTiles);
    }

    public void setListeners(TrafficLightDialogListener tdl, StatusTextListener tl){
        this.trafficLightDialogListener = tdl;
        this.textListener = tl;
    }

    /**
     * Checks if there is a traversable road or bridge tile at the given coordinate.
     * Used for vehicle path validation during movement.
     *
     * @param coord The coordinate to check.
     * @return True if a road or bridge exists at the position, false otherwise.
     */
    public boolean isRoadAt(Coordinate coord) {
        Point p = new Point(coord.getX(), coord.getY());

        for (RoadTile rt : roadTiles) {
            if (rt.getCoordinate().equals(p)) return true;
        }

        for (BridgeTile bt : bridgeTiles) {
            if (bt.getCoordinate().equals(p)) return true;
        }

        return false;
    }

    /**
     * Places the appropriate road element onto the map at the target tile.
     *
     * @param tile The base tile (GrassTile) where the road will be placed.
     * @param dir  The orientation direction of the road.
     * @param type The type of road (Straight, Corner, Intersection, etc.).
     * @return True if placement was successful, false otherwise.
     */
    public boolean placeRoad(Tile tile, Direction dir, RoadType type) {
        if (!(tile instanceof GrassTile grassTile)) return false;

        if (grassTile.getStop() != null) {
            textListener.showMessage("Cannot place road on a stop!");
            return false;
        }

        if(!grassTile.canPlaceOn()) return false;

        Point p = tile.getCoordinate();

        RoadTile roadTile = type.create(p.x, p.y, dir);
        roadTiles.add(roadTile);
        grassTile.addRoad(roadTile);

        return true;
    }

    /**
     * Places the appropriate bridge element onto the map at the target water tile.
     *
     * @param tile The base tile (WaterTile) where the bridge will be placed.
     * @param dir  The orientation direction of the bridge.
     * @param type The structural type of the bridge (Wooden, Stone, etc.).
     * @return True if placement was successful, false otherwise.
     */
    public boolean placeBridge(Tile tile, Direction dir, BridgeType type) {
        if (!(tile instanceof WaterTile waterTile)) return false;
        if(waterTile.getBridgeTile() != null) return false;

        Point p = tile.getCoordinate();

        BridgeTile bridgeTile = addBridge(p, dir, type);
        if (bridgeTile == null) return false;

        waterTile.addBridge(bridgeTile);

        return true;
    }

    public BridgeTile addBridge(Point p, Direction dir, BridgeType type) {
        if (hasDifferentNeighbourBridge(p, type, dir)) {
            textListener.showMessage("You cannot place different types of bridges next to each other!");
            return null;
        }

        ArrayList<Bridge> neighbours = findAllNeighbourBridges(p, type, dir);

        Bridge target;

        if (neighbours.isEmpty()) {
            target = new Bridge(type, 1.0f);
            bridges.add(target);
        } else {
            target = neighbours.get(0);
        }

        int futureSize = 1;
        for (Bridge b : neighbours) {
            futureSize += b.getBridgeTiles().size();
        }

        if (futureSize > target.getMaxDistance()) {
            textListener.showMessage("The bridge has reached its maximum length!");
            return null;
        }

        BridgeTile tile = new BridgeTile(p.x, p.y, dir, type);

        for (int i = 1; i < neighbours.size(); i++) {
            Bridge other = neighbours.get(i);
            for (BridgeTile t : other.getBridgeTiles()) {
                target.addToBridge(t);
            }
            bridges.remove(other);
        }

        target.addToBridge(tile);
        bridgeTiles.add(tile);
        return tile;
    }

    private boolean isNeighbour(BridgeTile tile, Point p, Direction dir) {
        Point coord = tile.getCoordinate();
        int dx = coord.x - p.x;
        int dy = coord.y - p.y;

        if (dir == Direction.EAST || dir == Direction.WEST) {
            return Math.abs(dx) == 1 && dy == 0;
        }
        if (dir == Direction.NORTH || dir == Direction.SOUTH) {
            return Math.abs(dy) == 1 && dx == 0;
        }
        return false;
    }

    private boolean hasDifferentNeighbourBridge(Point p, BridgeType type, Direction dir) {
        for (BridgeTile tile : bridgeTiles) {
            if (isNeighbour(tile, p, dir) && tile.getBridgeType() != type) {
                return true;
            }
        }
        return false;
    }

    private ArrayList<Bridge> findAllNeighbourBridges(Point p, BridgeType type, Direction dir) {
        ArrayList<Bridge> result = new ArrayList<>();
        for (BridgeTile tile : bridgeTiles) {
            if (tile.getBridgeType() != type) continue;
            if (isNeighbour(tile, p, dir)) {
                Bridge b = tile.getBridge();
                if (!result.contains(b)) result.add(b);
            }
        }
        return result;
    }

    public void deleteBridge(BridgeTile tile) {
        bridgeTiles.remove(tile);
    }
    private RoadTile getRoadTileAt(Point p) {
        for (RoadTile tile : roadTiles) {
            Point coord = tile.getCoordinate();
            if (coord.x == p.x && coord.y == p.y) return tile;
        }
        return null;
    }

    private boolean hasNeighbourStraightRoad(Point p) {
        for (RoadTile tile : roadTiles) {
            if (!(tile instanceof StraightRoadTile)) continue;

            Point coord = tile.getCoordinate();
            int dx = coord.x - p.x;
            int dy = coord.y - p.y;

            if (Math.abs(dx) + Math.abs(dy) != 1) continue;

            boolean vertical   = tile.canGo(Direction.NORTH) && tile.canGo(Direction.SOUTH);
            boolean horizontal = tile.canGo(Direction.EAST)  && tile.canGo(Direction.WEST);

            if (vertical   && dx == -1) return true;
            if (horizontal && dy == -1) return true;
        }
        return false;
    }

    /**
     * Finds the coordinate of the adjacent road tile that logically belongs to this stop.
     * To maintain consistency with placement rules, it only checks the tiles below (Y-1)
     * and to the left (X-1). This prevents stops from accidentally connecting to
     * incorrect roads when placed in tight areas (e.g., between two parallel roads).
     * * @param p The coordinate of the stop tile on the grass.
     * @return The coordinate of the corresponding straight road tile for navigation.
     */
    private Coordinate findNeighbourRoadCoordinate(Point p) {
        // Valid offsets based on placement rules
        // {-1, 0} is road to the left (stop is placed to the right)
        // {0, -1} is road below (stop is placed above)
        int[][] offsets = {{-1, 0}, {0, -1}};
        for (int[] off : offsets) {
            Point candidate = new Point(p.x + off[0], p.y + off[1]);
            if (getRoadTileAt(candidate) != null) {
                return new Coordinate(candidate.x, candidate.y);
            }
        }
        // Fallback: use the stop position itself if no valid connection found.
        return new Coordinate(p.x, p.y);
    }

    public boolean placeTrafficLight(Point p) {
        RoadTile tile = getRoadTileAt(p);

        if (tile == null || tile.getOutCount() < 3) return false;

        if(tile instanceof IntersectionRoadTile i){
            if (i.getTrafficLight() != null) {
                textListener.showMessage("Traffic light already exists here!");
                return false;
            }

            TrafficLight light = new TrafficLight();

            trafficLightDialogListener.onOpenDialog(i, light);

            i.setTrafficLight(light);
            trafficLights.add(light);

            return true;
        }

        return false;
    }

    public boolean placeStop(Tile tile) {
        if (!(tile instanceof GrassTile g)) return false;
        if(g.getStop() != null) return false;

        Point p = tile.getCoordinate();
        if (!hasNeighbourStraightRoad(p)) {
            textListener.showMessage("Stop can only be placed above a straight road or to the right of it!");
            return false;
        }

        Stop stop = new Stop("Stop", new Coordinate(p.x, p.y));
        Coordinate roadCoord = findNeighbourRoadCoordinate(p);
        stop.setRoadCoordinate(roadCoord);

        stopTiles.add(stop);
        g.addStop(stop);
        return true;
    }

    public DeleteResult remove(Tile tile) {

        if (tile instanceof GrassTile g) {

            if (g.getStop() != null) {
                return removeStop(g);
            }

            RoadTile r = g.getRoadTile();
            if (r == null) return DeleteResult.NONE;

            if (r instanceof IntersectionRoadTile i && i.getTrafficLight() != null) {
                return removeTrafficLight(i);
            }

            return removeRoad(g);
        }

        if (tile instanceof WaterTile w && w.getBridgeTile() != null) {
            return removeBridge(w.getBridgeTile(), w, tile.getCoordinate());
        }

        return DeleteResult.NONE;
    }

    private DeleteResult removeRoad(GrassTile g) {
        RoadTile road = g.getRoadTile();
        if (road == null) return DeleteResult.NONE;

        if (isTileUsed(road)) {
            textListener.showMessage("This road is in use!");
            return DeleteResult.NONE;
        }

        g.removeRoad();
        return roadTiles.remove(road) ?  DeleteResult.ROAD: DeleteResult.NONE;
    }

    /**
     * Checks if a road tile is currently in use by any vehicle or acts as a connection point for a stop.
     * Prevents deletion of active infrastructure.
     *
     * @param road The road tile to check.
     * @return True if the road is currently in use, false if it can be safely removed.
     */
    public boolean isTileUsed(RoadTile road) {
        if (road == null) return false;

        Coordinate target = new Coordinate(
                road.getCoordinate().x,
                road.getCoordinate().y
        );

        if (vehicleManager.isCoordinateUsed(target)) {
            return true;
        }

        for (Stop stop : stopTiles) {
            if (target.equals(stop.getRoadCoordinate())) {
                return true;
            }
        }

        return false;
    }

    private DeleteResult removeBridge(BridgeTile bridgeTile, WaterTile w, Point p) {
        if (isTileUsed(bridgeTile)) {
            textListener.showMessage("This bridge is in use!");
            return DeleteResult.NONE;
        }
        Bridge bridge = bridgeTile.getBridge();
        w.removeBridge();
        boolean deletedFromBridge      = bridge.deleteBridgeTile(bridgeTile);
        boolean removedFromBridgeTiles = bridgeTiles.removeIf(tile -> tile.getCoordinate().equals(p));
        return (deletedFromBridge && removedFromBridgeTiles) ? DeleteResult.BRIDGE : DeleteResult.NONE;
    }

    private DeleteResult removeStop(GrassTile g) {
        if (g.getStop() != null) {
            Stop stop = g.getStop();

            if (vehicleManager.isStopUsed(stop)) {
                textListener.showMessage("This stop is used by a vehicle!");
                return DeleteResult.NONE;
            }

            g.removeStop();
            return stopTiles.remove(stop) ? DeleteResult.STOP : DeleteResult.NONE;
        }
        return DeleteResult.NONE;
    }


    private DeleteResult removeTrafficLight(RoadTile road) {
        if(road instanceof IntersectionRoadTile i){
            TrafficLight light = i.getTrafficLight();
            if (light != null) {
                i.removeTrafficLight();
                return trafficLights.remove(light) ? DeleteResult.TRAFFIC_LIGHT : DeleteResult.NONE;
            }
        }
        return DeleteResult.NONE;
    }

    /**
     * Searches for a Stop object at the specified grid coordinates.
     */
    public Stop getStopAt(int x, int y) {
        for (Stop stop : stopTiles) {
            if (stop.getX() == x && stop.getY() == y) return stop;
        }
        return null;
    }

    /**
     * Finds and returns a Stop based on its adjacent road coordinate.
     * This is essential for vehicles to identify which stop they have arrived at,
     * since vehicles navigate using road coordinates rather than the stop's grass tile coordinate.
     *
     * @param coord The road coordinate to check.
     * @return The {@link Stop} associated with the given road coordinate, or null if none exists.
     */
    public Stop getStopByRoadCoordinate(Coordinate coord) {
        for (Stop stop : stopTiles) {
            if (stop.getRoadCoordinate().equals(coord)) return stop;
        }
        return null;
    }

    public List<RoadTile> getRouteBetween(List<Stop> stops){
        return this.routeFinder.getRouteThroughStops(stops);
    }

    /**
     * Updates components bound to the road network (e.g., Traffic Lights) according to the elapsed time.
     *
     * @param deltaTime The time elapsed since the last frame.
     */
    public void update(float deltaTime) {
        for (TrafficLight light : trafficLights) {
            light.update(deltaTime);
        }
    }

    public TrafficLight getTrafficLightAt(Coordinate coord) {
        Point p = new Point(coord.getX(), coord.getY());

        for (RoadTile tile : roadTiles) {
            if (tile.getCoordinate().equals(p)) {
                if (tile instanceof IntersectionRoadTile i) {
                    return i.getTrafficLight();
                }
            }
        }
        return null;
    }
}