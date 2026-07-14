package com.transit_trouble.screens.game;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.transit_trouble.models.utils.Direction;

public class TileMap {
    public TiledMap map;
    public OrthogonalTiledMapRenderer mapRenderer;

    public TileMap(TiledMap map, OrthogonalTiledMapRenderer mapRenderer) {
        this.mapRenderer = mapRenderer;
        this.map = map;
    }

    public void setTileAt(int x, int y, int tileId, int layerIndex, Direction direction){
        TiledMapTileLayer layer2 = (TiledMapTileLayer) map.getLayers().get(layerIndex);

        TiledMapTile tile = map.getTileSets().getTile(tileId);

        TiledMapTileLayer.Cell cell = new TiledMapTileLayer.Cell();
        cell.setTile(tile);
        cell.setRotation(Direction.toRotation(direction));

        layer2.setCell(x, y, cell);
    }

    public void setTreeAt(int x, int y, int count){
        TiledMapTileLayer layer2 = (TiledMapTileLayer) map.getLayers().get(1);

        TiledMapTile tile = map.getTileSets().getTile(getIdByTreeCount(count));

        TiledMapTileLayer.Cell cell = new TiledMapTileLayer.Cell();
        cell.setTile(tile);

        layer2.setCell(x, y, cell);
    }

    private int getIdByTreeCount(int id){
        return switch (id) {
            case 3 -> 67;
            case 1 -> 71;
            case 2 -> 69;
            case 4 -> 81;
            default -> 0;
        };
    }



    public int getTileFromBase(int x, int y){
        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(0);
        return layer.getCell(x,y).getTile().getId();
    }

    public int getTileFromSecondLayer(int x, int y){
        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get(1);

        TiledMapTileLayer.Cell cell = layer.getCell(x,y);

        if (cell == null || cell.getTile() == null) {
            return -1;
        }

        return cell.getTile().getId();
    }

    public int getMapHeight(){
       return  map.getProperties().get("height", Integer.class);
    }

    public int getMapWidth(){
        return map.getProperties().get("width", Integer.class);
    }

    public int getTileHeight(){
        return map.getProperties().get("tileheight", Integer.class);
    }

    public int getTileWidth(){
        return map.getProperties().get("tileheight", Integer.class);
    }

    public void dispose(){
        this.map.dispose();
        this.mapRenderer.dispose();
    }
}
