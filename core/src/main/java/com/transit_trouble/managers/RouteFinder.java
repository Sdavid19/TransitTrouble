package com.transit_trouble.managers;

import com.transit_trouble.models.tiles.BridgeTile.BridgeTile;
import com.transit_trouble.models.tiles.RoadTile.RoadTile;
import com.transit_trouble.models.utils.Direction;
import com.transit_trouble.models.vehicles.Coordinate;
import com.transit_trouble.models.roadobject.Stop;

import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Responsible for calculating navigation routes for vehicles across the road and bridge network.
 * Utilizes a Breadth-First Search (BFS) algorithm to find the shortest continuous path between tiles.
 */
public class RouteFinder {
    private final List<RoadTile> roadTiles;
    private final List<BridgeTile> bridgeTiles;

    public RouteFinder(List<RoadTile> roadTiles, List<BridgeTile> bridgeTiles) {
        this.roadTiles = roadTiles;
        this.bridgeTiles = bridgeTiles;
    }

    /**
     * Retrieves the road or bridge tile at the specified coordinate.
     *
     * @param c The coordinate to look up.
     * @return The found RoadTile or BridgeTile, or null if no valid tile exists at the location.
     */
    private RoadTile getTileAtCoordinate(Coordinate c) {
        Point p = new Point(c.getX(), c.getY());
        for (RoadTile rt : roadTiles) {
            if (rt.getCoordinate().equals(p)) return rt;
        }
        for (BridgeTile bt : bridgeTiles) {
            if (bt.getCoordinate().equals(p)) return bt;
        }
        return null;
    }

    /**
     * Finds the adjacent road tile in a specified direction.
     *
     * @param tile The reference tile.
     * @param dir  The direction to check for a neighbor.
     * @return The neighboring RoadTile, or null if none exists.
     */
    private RoadTile getNeighbour(RoadTile tile, Direction dir) {
        Point p = tile.getCoordinate();
        Point neighbourCoord = switch (dir) {
            case NORTH -> new Point(p.x, p.y + 1);
            case SOUTH -> new Point(p.x, p.y - 1);
            case EAST  -> new Point(p.x + 1, p.y);
            case WEST  -> new Point(p.x - 1, p.y);
        };
        return getTileAtCoordinate(new Coordinate(neighbourCoord.x, neighbourCoord.y));
    }

    /**
     * Finds the shortest path between a starting road tile and a destination road tile.
     * Implements a Breadth-First Search (BFS) algorithm to guarantee the shortest route.
     *
     * @param start The starting RoadTile.
     * @param end   The destination RoadTile.
     * @return A list of RoadTiles representing the path from start to end, or null if no path is found.
     */
    private List<RoadTile> getRouteBetween(RoadTile start, RoadTile end) {
        if (start == null || end == null) return null;

        Queue<RoadTile> queue = new LinkedList<>();
        Map<RoadTile, RoadTile> prev = new HashMap<>();
        Set<RoadTile> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            RoadTile current = queue.poll();
            if (current.equals(end)) break;

            for (Direction dir : Direction.values()) {
                if (!current.canGo(dir)) continue;
                RoadTile neighbour = getNeighbour(current, dir);
                if (neighbour != null && !visited.contains(neighbour)) {
                    visited.add(neighbour);
                    prev.put(neighbour, current);
                    queue.add(neighbour);
                }
            }
        }

        List<RoadTile> path = new ArrayList<>();
        RoadTile at = end;
        while (at != null && prev.containsKey(at)) {
            path.add(at);
            at = prev.get(at);
        }
        if (at == start) path.add(start);

        Collections.reverse(path);
        return path.isEmpty() ? null : path;
    }

    /**
     * Calculates a complete, continuous route traversing through multiple stops in a specified order.
     * Merges the individual path segments between each consecutive pair of stops into a single route.
     *
     * @param stops The list of stops the vehicle must visit in sequence.
     * @return The complete merged route as a list of RoadTiles, or null if any segment is unreachable.
     */
    public List<RoadTile> getRouteThroughStops(List<Stop> stops) {
        if (stops == null || stops.size() < 2) return null;

        List<RoadTile> fullPath = new ArrayList<>();

        for (int i = 0; i < stops.size() - 1; i++) {
            RoadTile start = getTileAtCoordinate(stops.get(i).getRoadCoordinate());
            RoadTile end   = getTileAtCoordinate(stops.get(i + 1).getRoadCoordinate());

            if (start == null) {
                return null;
            }
            if (end == null) {
                return null;
            }

            List<RoadTile> segment = getRouteBetween(start, end);
            if (segment == null || segment.isEmpty()) {
                return null;
            }

            if (i == 0) {
                fullPath.addAll(segment);
            } else {
                fullPath.addAll(segment.subList(1, segment.size()));
            }
        }

        return fullPath;
    }
}