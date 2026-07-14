package com.transit_trouble.screens.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.transit_trouble.controllers.GameController;
import com.transit_trouble.models.items.*;
import com.transit_trouble.models.utils.Direction;

/**
 * Manages the main game camera, the minimap, and the conversion between screen coordinates and world grid coordinates.
 * Handles camera movement (panning and zooming), renders the minimap with a viewport indicator,
 * and draws the transparent hover preview of items being placed on the map.
 */
public class CameraManager {

    private final Toolbox toolbox;
    private final InformationBox informationBox;

    private final ShapeRenderer shapeRenderer;

    private final GameController controller;
    private final TransitAssetManager assetManager;
    private final TileMap mapManager;

    private final OrthographicCamera camera;
    private final OrthographicCamera minimapCamera;

    private float lastX, lastY;
    private boolean draggingRight = false;

    private final float dragSensitivity = 0.6f;

    public int hoverTileX = -1;
    public int hoverTileY = -1;

    private int minimapX;
    private int minimapY;

    private static final int MINIMAP_WIDTH = 150;
    private static final int MINIMAP_HEIGHT = 150;
    private static final int MINIMAP_BORDER = 2;


    /**
     * Constructs a new CameraManager and initializes both the main and minimap cameras.
     *
     * @param camera         The main orthographic camera for the game world.
     * @param mapManager     The TileMap wrapper containing map properties and renderer.
     * @param controller     The main game controller handling user actions.
     * @param assetManager   The asset manager to fetch textures for hover previews.
     * @param toolbox        The UI toolbox reference used for layout calculations.
     * @param informationBox The UI information box reference used for layout calculations.
     */
    public CameraManager(
            OrthographicCamera camera,
            TileMap mapManager,
            GameController controller,
            TransitAssetManager assetManager,
            Toolbox toolbox,
            InformationBox informationBox
    ) {
        this.camera = camera;
        this.minimapCamera = new OrthographicCamera();
        this.mapManager = mapManager;
        this.controller = controller;
        this.toolbox = toolbox;
        this.informationBox = informationBox;
        this.assetManager = assetManager;
        this.shapeRenderer = new ShapeRenderer();

        float mapWidth = mapManager.getMapWidth() * mapManager.getTileWidth();
        float mapHeight = mapManager.getMapHeight() * mapManager.getTileHeight();

        minimapCamera.setToOrtho(false, mapWidth, mapHeight);
        minimapCamera.position.set(mapWidth / 2f, mapHeight / 2f, 0);
        minimapCamera.update();
    }

    /**
     * Provides the input adapter to handle mouse events related to the camera and map interaction.
     * Manages right-click dragging for panning, CTRL+scroll for zooming, and left-clicks for map interactions.
     *
     * @param uiStage The stage containing UI elements, used to ignore clicks that hit the UI.
     * @return An InputAdapter configured for camera and map controls.
     */
    public InputAdapter getInputAdapter(Stage uiStage) {
        return new InputAdapter() {

            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {

                if (handleMinimapClick(screenX, screenY)) return true;

                Actor hit = uiStage.hit(screenX, Gdx.graphics.getHeight() - screenY, true);
                if (hit != null) return false;

                if (button == Input.Buttons.RIGHT) {
                    lastX = screenX;
                    lastY = screenY;
                    draggingRight = true;
                } else if (button == Input.Buttons.LEFT) {
                    updateHoverTile();
                    /** Routes the click through handleMapClick to manage route planning and placement. */
                    controller.handleMapClick(hoverTileX, hoverTileY);
                }

                return true;
            }

            @Override
            public boolean touchDragged(int screenX, int screenY, int pointer) {
                if (draggingRight) {

                    float deltaX = lastX - screenX;
                    float deltaY = screenY - lastY;

                    camera.position.add(
                            deltaX * camera.zoom * dragSensitivity,
                            deltaY * camera.zoom * dragSensitivity,
                            0
                    );

                    clampCamera();
                    camera.update();

                    lastX = screenX;
                    lastY = screenY;
                }

                return true;
            }

            @Override
            public boolean touchUp(int screenX, int screenY, int pointer, int button) {
                if (button == Input.Buttons.RIGHT) {
                    draggingRight = false;
                }
                return true;
            }

            @Override
            public boolean scrolled(float amountX, float amountY) {

                if (!Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT)) {
                    return false;
                }

                camera.zoom += amountY * 0.01f;

                float maxZoom;

                switch (mapManager.getMapHeight()) {
                    case 50:
                        maxZoom = 1.112f;
                        break;
                    case 60:
                        maxZoom = 1.35f;
                        break;
                    case 70:
                        maxZoom = 1.56f;
                        break;
                    default:
                        maxZoom = 1.112f;
                }

                camera.zoom = Math.max(0.15f, Math.min(maxZoom, camera.zoom));

                clampCamera();
                camera.update();

                return true;
            }
        };
    }

    /**
     * Translates current mouse screen coordinates into world grid coordinates.
     * Stores the result in {@code hoverTileX} and {@code hoverTileY}.
     */
    public void updateHoverTile() {

        float viewportX = toolbox.getWidth();
        float viewportY = 0;

        float viewportWidth = Gdx.graphics.getWidth() - toolbox.getWidth();
        float viewportHeight = Gdx.graphics.getHeight() - informationBox.getHeight();

        Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);

        camera.unproject(mouse, viewportX, viewportY, viewportWidth, viewportHeight);

        int tileWidth = mapManager.getTileWidth();
        int tileHeight = mapManager.getTileHeight();

        hoverTileX = (int)(mouse.x / tileWidth);
        hoverTileY = (int)(mouse.y / tileHeight);
    }

    /**
     * Restricts the main camera's position to ensure the player cannot pan outside the boundaries of the map.
     */
    private void clampCamera() {

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        float mapWidth = mapManager.getMapWidth() * mapManager.getTileWidth();
        float mapHeight = mapManager.getMapHeight() * mapManager.getTileHeight();

        float x = Math.max(halfWidth, Math.min(camera.position.x, mapWidth - halfWidth));
        float y = Math.max(halfHeight, Math.min(camera.position.y, mapHeight - halfHeight));

        camera.position.set(x, y, 0);
        camera.update();
    }

    public OrthographicCamera getCamera() { return camera; }
    public OrthographicCamera getMinimapCamera() { return minimapCamera; }


    /**
     * Detects if the user clicked inside the minimap UI and moves the main camera to the corresponding location.
     *
     * @param screenX The X coordinate of the mouse click.
     * @param screenY The Y coordinate of the mouse click.
     * @return True if the click was handled by the minimap, false otherwise.
     */
    private boolean handleMinimapClick(int screenX, int screenY) {

        updateMinimapPosition();

        int y = Gdx.graphics.getHeight() - screenY;
        if(screenX >= minimapX && screenX <= minimapX + MINIMAP_WIDTH &&
                y >= minimapY && y <= minimapY + MINIMAP_HEIGHT) {

            float localX = (screenX - minimapX) / (float) MINIMAP_WIDTH;
            float localY = (y - minimapY) / (float) MINIMAP_HEIGHT;

            float mapWidth = mapManager.getMapWidth() * mapManager.getTileWidth();
            float mapHeight = mapManager.getMapHeight() * mapManager.getTileHeight();

            float worldX = localX * mapWidth;
            float worldY = localY * mapHeight;

            float halfWidth = camera.viewportWidth * camera.zoom / 2f;
            float halfHeight = camera.viewportHeight * camera.zoom / 2f;

            worldX = Math.max(halfWidth, Math.min(worldX, mapWidth - halfWidth));
            worldY = Math.max(halfHeight, Math.min(worldY, mapHeight - halfHeight));

            camera.position.set(worldX, worldY, 0);
            camera.update();

            return true;
        }

        return false;
    }

    /**
     * Renders a semi-transparent preview of the currently selected shop item
     * underneath the mouse cursor, aligned to the grid.
     *
     * @param batch The SpriteBatch used for drawing the textures.
     */
    public void renderHover(SpriteBatch batch) {
        if (hoverTileX < 0 || hoverTileY < 0) return;

        int tileWidth = mapManager.getTileWidth();
        int tileHeight = mapManager.getTileHeight();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        Item item = this.controller.getSelectedItemFromShop();

        if (item instanceof PlaceableItem p) {
            batch.setColor(1, 1, 1, 0.5f);

            Texture texture = this.assetManager.getById(p.getTileId());

            TextureRegion region = new TextureRegion(texture);
            float originX = tileWidth / 2f;
            float originY = tileHeight / 2f;

            float rotation = 0f;

            Item selectedItem = this.controller.getSelectedItemFromShop();

            if(selectedItem instanceof RoadItem r){
                rotation = Direction.directionToDegrees(r.getDir());
            } else if(selectedItem instanceof BridgeItem b){
                rotation = Direction.directionToDegrees(b.getDir());
            }

            batch.draw(
                    region,
                    hoverTileX * tileWidth,
                    hoverTileY * tileHeight,
                    originX,
                    originY,
                    tileWidth,
                    tileHeight,
                    1f,
                    1f,
                    rotation
            );

        } else {
            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            Texture fallbackTexture = new Texture(pixmap);
            pixmap.dispose();

            batch.setColor(0.5f, 0.5f, 0.5f, 0.5f);
            batch.draw(fallbackTexture, hoverTileX * tileWidth, hoverTileY * tileHeight, tileWidth, tileHeight);
        }

        batch.setColor(1,1,1,1);
        batch.end();
    }

    /**
     * Recalculates the position of the minimap on the screen based on the current window size.
     */
    public void updateMinimapPosition() {
        minimapX = Gdx.graphics.getWidth() - MINIMAP_WIDTH - 10;
        minimapY = 10;
    }


    /**
     * Renders the minimap in the corner of the screen, including its background border,
     * the scaled-down map tiles, and the camera viewport rectangle.
     *
     * @param mapRenderer The renderer responsible for drawing the TiledMap.
     */
    public void renderMinimap(MapRenderer mapRenderer) {
        updateMinimapPosition();

        OrthographicCamera uiCamera = new OrthographicCamera();
        uiCamera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        uiCamera.update();

        shapeRenderer.setProjectionMatrix(uiCamera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 0, 0, 1);
        shapeRenderer.rect(
                minimapX - MINIMAP_BORDER,
                minimapY - MINIMAP_BORDER,
                MINIMAP_WIDTH + MINIMAP_BORDER * 2,
                MINIMAP_HEIGHT + MINIMAP_BORDER * 2
        );
        shapeRenderer.end();

        Gdx.gl.glViewport(minimapX, minimapY, MINIMAP_WIDTH, MINIMAP_HEIGHT);

        mapRenderer.setView(minimapCamera);
        mapRenderer.render();

        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        projectCurrentPlayerView(shapeRenderer, uiCamera);

    }

    /**
     * Calculates and draws a white rectangular outline on the minimap,
     * representing the exact area of the world currently visible to the player.
     *
     * @param shapeRenderer The ShapeRenderer used to draw the bounding box.
     * @param uiCamera      The UI camera to ensure correct 2D projection on the screen.
     */
    private void projectCurrentPlayerView(ShapeRenderer shapeRenderer, OrthographicCamera uiCamera) {
        float mapWidth = mapManager.getMapWidth() * mapManager.getTileWidth();
        float mapHeight = mapManager.getMapHeight() * mapManager.getTileHeight();

        float camWidthWorld = camera.viewportWidth * camera.zoom;
        float camHeightWorld = camera.viewportHeight * camera.zoom;

        float camLeft = camera.position.x - camWidthWorld / 2f;
        float camBottom = camera.position.y - camHeightWorld / 2f;

        float rectX = minimapX + (camLeft / mapWidth) * MINIMAP_WIDTH;
        float rectY = minimapY + (camBottom / mapHeight) * MINIMAP_HEIGHT;
        float rectWidth = (camWidthWorld / mapWidth) * MINIMAP_WIDTH;
        float rectHeight = (camHeightWorld / mapHeight) * MINIMAP_HEIGHT;

        shapeRenderer.setProjectionMatrix(uiCamera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1, 1, 1, 1);
        shapeRenderer.rect(rectX, rectY, rectWidth, rectHeight);
        shapeRenderer.end();
    }

    /**
     * Called when the game window is resized. Re-evaluates camera boundaries and minimap position.
     */
    public void resize() {
        clampCamera();
        minimapCamera.update();
        this.updateMinimapPosition();
    }

    public void dispose(){
        this.shapeRenderer.dispose();
    }
}