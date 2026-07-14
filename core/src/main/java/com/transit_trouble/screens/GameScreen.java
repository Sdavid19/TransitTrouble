package com.transit_trouble.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.transit_trouble.GameEngine;
import com.transit_trouble.controllers.GameController;
import com.transit_trouble.loaders.MapLoader;
import com.transit_trouble.models.GameTimer;
import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.vehicles.Vehicle;
import com.transit_trouble.models.vehicles.Coordinate;
import com.transit_trouble.screens.game.CameraManager;
import com.transit_trouble.screens.game.InformationBox;
import com.transit_trouble.screens.game.PauseMenu;
import com.transit_trouble.screens.game.Toolbox;
import com.transit_trouble.screens.game.*;

import java.util.List;

/**
 * Main game screen class responsible for rendering the map, UI, and active vehicles.
 */
public class GameScreen implements Screen {

    private final GameEngine gameEngine;
    private Stage uiStage;
    private Skin skin;
    private TileMap tileMap;
    private CameraManager cameraManager;

    private final TransitAssetManager assetManager;
    private final SpriteBatch batch;
    private final GameController controller;

    private InformationBox informationBox;
    private Toolbox toolbox;

    private PauseMenu pauseMenu;
    private  TrafficLightDialog trafficLightDialog;

    private GameTimer gameTimer;
    private MapLoader mapLoader;

    public GameScreen(GameEngine engine){
        this.gameEngine = engine;
        assetManager = engine.assetManager;
        batch = new SpriteBatch();
        controller = new GameController(gameEngine.gameManager);
        assetManager.finishLoading();
    }

    @Override
    public void show() {
        uiStage = new Stage(new ScreenViewport());
        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));

        //init View
        initMap();
        initUI();
        initCamera();

        //add listeners
        controller.setViews(toolbox, informationBox, tileMap, trafficLightDialog);

        gameEngine.gameManager.natureManager.setListener(controller);
        gameEngine.gameManager.roadManager.setListeners(controller, controller);
        gameEngine.gameManager.vehicleManager.setActivityListener(controller);

        //load map from TileMap
        mapLoader = new MapLoader(gameEngine.gameManager, tileMap);
        this.mapLoader.loadMap();

       InputAdapter vehicleClickAdapter =   new InputAdapter() {
            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                if (button != Input.Buttons.LEFT) return false;

                if (controller.getSelectedItemFromShop() != null) {
                    return false;
                }

                Vector3 worldPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);

                float viewportX = toolbox.getWidth();
                float viewportY = 0;
                float viewportWidth = Gdx.graphics.getWidth() - toolbox.getWidth();
                float viewportHeight = Gdx.graphics.getHeight() - informationBox.getHeight();

                cameraManager.getCamera().unproject(worldPos, viewportX, viewportY, viewportWidth, viewportHeight);

                var vehicles = controller.getVehicles();
                if (vehicles == null || vehicles.isEmpty()) return false;

                for (Vehicle v : vehicles) {
                    if (v.getRoute() == null || v.getActTile() >= v.getRoute().size()) continue;

                    Coordinate current = v.getRoute().get(v.getActTile());
                    float drawX = current.getX();
                    float drawY = current.getY();

                    if (v.getActTile() < v.getRoute().size() - 1) {
                        Coordinate next = v.getRoute().get(v.getActTile() + 1);
                        float progress = v.getProgress();
                        drawX = current.getX() + (next.getX() - current.getX()) * progress;
                        drawY = current.getY() + (next.getY() - current.getY()) * progress;
                    }

                    float vehicleW = tileMap.getTileWidth() * 0.8f;
                    float vehicleH = tileMap.getTileHeight() * 0.8f;
                    float offset = tileMap.getTileWidth() * 0.1f;

                    float vehicleLeft = drawX * tileMap.getTileWidth()  + offset;
                    float vehicleBottom = drawY * tileMap.getTileHeight() + offset;

                    if (worldPos.x >= vehicleLeft && worldPos.x <= vehicleLeft + vehicleW &&
                            worldPos.y >= vehicleBottom && worldPos.y <= vehicleBottom + vehicleH) {

                        controller.setVehicleForSell(v);

                        return true;
                    }
                }

                return false;
            }
        };

        //input listeners
        InputAdapter keyboardAdapter = new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.ENTER) {
                    controller.finalizeVehiclePurchase();
                    return true;
                }
                if (keycode == Input.Keys.ESCAPE) {
                    controller.deselectItem();
                    return true;
                }
                return false;
            }
        };

        InputMultiplexer multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(pauseMenu.getInputAdapter());
        multiplexer.addProcessor(keyboardAdapter);
        multiplexer.addProcessor(uiStage);
        multiplexer.addProcessor(vehicleClickAdapter);
        multiplexer.addProcessor(cameraManager.getInputAdapter(uiStage));
        multiplexer.addProcessor(toolbox.getRotateItemInputAdapter());
        Gdx.input.setInputProcessor(multiplexer);
    }

    private void initMap() {
        String path;
        int size;

        switch (gameEngine.gameManager.selectedMap) {
            case MAP1:
                path = "maps/terkep1.tmx";
                size = 50;
                break;
            case MAP2:
                path = "maps/terkep2.tmx";
                size = 60;
                break;
            case MAP3:
                path = "maps/terkep3.tmx";
                size = 70;
                break;
            default:
                path = "maps/terkep1.tmx";
                size = 50;
        }

        TiledMap map = new TmxMapLoader().load(path);
        OrthogonalTiledMapRenderer mapRenderer = new OrthogonalTiledMapRenderer(map, 1f);
        tileMap = new TileMap(map, mapRenderer);

        gameEngine.gameManager.mapManager.setSizesAndMakeMap(size, size);
    }

    private void initCamera() {
        float uiTop = 80;
        float uiLeft = Gdx.graphics.getWidth() / 4f;

        OrthographicCamera camera = new OrthographicCamera(
                Gdx.graphics.getWidth() - uiLeft,
                Gdx.graphics.getHeight() - uiTop
        );
        camera.zoom = 1f;

        int mapWidth = tileMap.map.getProperties().get("width", Integer.class) *
                tileMap.map.getProperties().get("tilewidth", Integer.class);
        int mapHeight = tileMap.map.getProperties().get("height", Integer.class) *
                tileMap.map.getProperties().get("tileheight", Integer.class);

        camera.position.set(mapWidth/2f, mapHeight/2f, 0);
        camera.update();

        OrthographicCamera minimapCamera = new OrthographicCamera();
        minimapCamera.setToOrtho(false, mapWidth, mapHeight);
        minimapCamera.position.set(mapWidth / 2f, mapHeight / 2f, 0);
        minimapCamera.update();

        cameraManager = new CameraManager(camera, tileMap, controller, assetManager, toolbox, informationBox);
        cameraManager.updateMinimapPosition();
    }

    private void initUI() {
        Table root = new Table();
        root.setFillParent(true);
        root.setTouchable(Touchable.childrenOnly);
        uiStage.addActor(root);

        pauseMenu = new PauseMenu(uiStage, skin, gameEngine);
        trafficLightDialog = new TrafficLightDialog(uiStage, skin);
        gameTimer = new GameTimer();
        gameTimer.start();

        informationBox = new InformationBox(skin, controller, gameTimer, new float[]{2.0f, 4.0f});
        informationBox.setTouchable(Touchable.enabled);

        toolbox = new Toolbox(skin, controller, assetManager);
        toolbox.setTouchable(Touchable.enabled);

        controller.setViews(toolbox, informationBox, tileMap, trafficLightDialog);

        root.top().left();
        root.add(informationBox).expandX().fillX().height(80).colspan(2);
        root.row();
        root.add(toolbox).width(Gdx.graphics.getWidth() / 4f).expandY().fillY();

        Table emptyGameArea = new Table();
        root.add(emptyGameArea).expand().fill();
    }

    @Override
    public void render(float delta) {
        gameEngine.gameManager.update(delta);
        cameraManager.updateHoverTile();
        gameTimer.update(delta, gameEngine.gameManager.getTimeMultiplier());

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float uiTop = informationBox.getHeight();
        float uiLeft = toolbox.getWidth();
        int gameWidth = (int)(Gdx.graphics.getWidth() - uiLeft);
        int gameHeight = (int)(Gdx.graphics.getHeight() - uiTop);

        Gdx.gl.glViewport((int)uiLeft, 0, gameWidth, gameHeight);

        tileMap.mapRenderer.setView(cameraManager.getCamera());
        tileMap.mapRenderer.render();

        batch.setProjectionMatrix(cameraManager.getCamera().combined);
        batch.begin();
        List<Vehicle> vehicles = this.controller.getVehicles();
        if (vehicles != null) {
            for (Vehicle v : vehicles) {
                Texture vTex = assetManager.get(v.getAsset());
                float tileW = tileMap.getTileWidth();
                float tileH = tileMap.getTileHeight();

                if (v.getRoute() != null && v.getActTile() < v.getRoute().size()) {
                    Coordinate currentPos = v.getRoute().get(v.getActTile());

                    float drawX = currentPos.getX();
                    float drawY = currentPos.getY();
                    float rotation = 0f;

                    /**
                     * Calculates smooth transition to the next tile using Linear Interpolation (Lerp)
                     * and determines the rotation angle based on the movement direction.
                     */
                    if (v.getActTile() < v.getRoute().size() - 1) {
                        Coordinate nextPos = v.getRoute().get(v.getActTile() + 1);
                        float progress = v.getProgress();

                        // Linear Interpolation (Lerp) between current tile and next tile
                        drawX = currentPos.getX() + (nextPos.getX() - currentPos.getX()) * progress;
                        drawY = currentPos.getY() + (nextPos.getY() - currentPos.getY()) * progress;

                        // Calculate direction vector for rotation
                        float dx = nextPos.getX() - currentPos.getX();
                        float dy = nextPos.getY() - currentPos.getY();

                        // Only calculate rotation if the vehicle is actively moving
                        if (dx != 0 || dy != 0) {
                            rotation = (float) Math.toDegrees(Math.atan2(dy, dx));
                        }
                    }

                    // We use TextureRegion to allow rotation around the center
                    TextureRegion region = new TextureRegion(vTex);
                    float vehicleWidth = tileW * 0.8f;
                    float vehicleHeight = tileH * 0.8f;

                    batch.draw(
                            region,
                            drawX * tileW + (tileW * 0.1f), // X with 10% offset
                            drawY * tileH + (tileH * 0.1f), // Y with 10% offset
                            vehicleWidth / 2f,              // Origin X (for rotation center)
                            vehicleHeight / 2f,             // Origin Y (for rotation center)
                            vehicleWidth,
                            vehicleHeight,
                            1f,                             // Scale X
                            1f,                             // Scale Y
                            rotation                        // Rotation in degrees
                    );
                }
            }
        }
        batch.end();

        cameraManager.renderHover(batch);

        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        uiStage.act(delta);
        informationBox.updateTimer();

        Vehicle selectedVehicle = this.controller.getSelectedVehicle();
        if(selectedVehicle != null){
            informationBox.updateVehicleLive(selectedVehicle);
        }

        Facility selectedFacility = this.controller.getSelectedFacility();
        if(selectedFacility != null){
            informationBox.updateFacilityLive(selectedFacility);
        }

        uiStage.draw();
        cameraManager.renderMinimap(tileMap.mapRenderer);
    }


    @Override
    public void resize(int width, int height) {
        uiStage.getViewport().update(width, height, true);
        cameraManager.resize();
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        uiStage.dispose();
        skin.dispose();
        tileMap.dispose();
        cameraManager.dispose();
        batch.dispose();
    }
}