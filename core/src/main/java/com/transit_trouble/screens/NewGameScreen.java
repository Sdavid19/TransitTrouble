package com.transit_trouble.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.transit_trouble.GameEngine;
import com.transit_trouble.managers.GameManager;
import com.transit_trouble.managers.Player;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Color;

/**
 * Represents the "New Game" menu screen in the application.
 * This screen allows the user to input their player name, select a map,
 * and start a new game session.
 */
public class NewGameScreen implements Screen {

    /** The main game engine instance used for screen transitions and core logic. */
    private GameEngine engine;

    /** The 2D scene graph containing all the UI actors. */
    private Stage stage;

    /** The graphical skin defining the appearance of the UI elements. */
    private Skin skin;

    /** Text field for the user to input their player name. */
    private TextField playerNameField;

    /** Button to confirm settings and start the game. */
    private TextButton startButton;

    /** Button to navigate back to the main menu. */
    private TextButton backButton;
    private Button selectedButton;
    private ShapeRenderer shapeRenderer = new ShapeRenderer();

    /**
     * Constructs a new {@code NewGameScreen}.
     * Initializes the UI stage, sets up the viewport, loads the UI skin,
     * and constructs the layout using a table.
     *
     * @param engine The main {@link GameEngine} instance.
     */
    public NewGameScreen(GameEngine engine) {
        this.engine = engine;

        // Set up the stage with a fixed virtual resolution (1280x720) that scales appropriately
        stage = new Stage(new FitViewport(1280, 720));

        // Load the default skin for UI components
        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));

        // Create the main table for layout management
        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        // Initialize UI elements (English labels)
        playerNameField = new TextField("", skin);
        playerNameField.setMessageText("Player Name");

        Label mapsLabel = new Label("Maps", skin);
        mapsLabel.setFontScale(2.5f);

        Button map1Button = createMapButton("Zsömleföld", "maps/terkep1.png", GameManager.MapType.MAP1);
        Button map2Button = createMapButton("Gyulafirátót", "maps/terkep2.png", GameManager.MapType.MAP2);
        Button map3Button = createMapButton("Bélörvényes", "maps/terkep3.png", GameManager.MapType.MAP3);

        // Scale up button texts for better readability
        //map1Button.getLabel().setFontScale(1.5f);
        //map2Button.getLabel().setFontScale(1.5f);
        //map3Button.getLabel().setFontScale(1.5f);

        map1Button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.gameManager.selectedMap = GameManager.MapType.MAP1;
            }
        });

        map2Button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.gameManager.selectedMap = GameManager.MapType.MAP2;
            }
        });

        map3Button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.gameManager.selectedMap = GameManager.MapType.MAP3;
            }
        });

        startButton = new TextButton("Start", skin);
        backButton = new TextButton("Back to Menu", skin);

        startButton.getLabel().setFontScale(1.5f);
        backButton.getLabel().setFontScale(1.5f);

        // Add event listener to handle starting the game
        startButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameManager.MapType selected = engine.gameManager.selectedMap;

                engine.gameManager = new GameManager();
                engine.gameManager.selectedMap = selected;

                String name = playerNameField.getText();
                if (!name.isEmpty()) {
                    engine.gameManager.player = new Player(name);
                }

                engine.setScreen(GameEngine.ScreenType.GAME);
            }
        });

        // Add event listener to handle navigation back to the main menu
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Back button pressed!");
                engine.setScreen(GameEngine.ScreenType.MENU);
            }
        });

        // Arrange the UI elements within the table
        table.add(playerNameField).colspan(3).width(400).height(60).padBottom(40).row();
        table.add(mapsLabel).colspan(3).padBottom(20).row();

        table.add(map1Button).pad(20).width(220).height(250);
        table.add(map2Button).pad(20).width(220).height(250);
        table.add(map3Button).pad(20).width(220).height(250).row();

        table.add(startButton).colspan(3).padTop(40).padBottom(15).width(250).height(60).row();
        table.add(backButton).colspan(3).padBottom(10).width(250).height(60);
    }

    private Button createMapButton(String text, String imagePath, GameManager.MapType mapType) {
        Texture texture = new Texture(Gdx.files.internal(imagePath));
        Image image = new Image(texture);

        image.setScaling(Scaling.fit);

        Label label = new Label(text, skin);
        label.setFontScale(1.5f);

        Button button = new Button(skin);

        Table content = new Table();
        content.add(image).expand().fill().row();
        content.add(label).padTop(10);

        button.add(content).expand().fill();

        // Klikk esemény
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.gameManager.selectedMap = mapType;
                updateSelection(button);
            }
        });

        return button;
    }

    private void updateSelection(Button newSelected) {
        if (selectedButton != null) {
            selectedButton.setChecked(false);
        }

        selectedButton = newSelected;
        selectedButton.setChecked(true);
    }

    private void drawSelectionBorder() {
        if (selectedButton == null) return;

        shapeRenderer.setProjectionMatrix(stage.getCamera().combined);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.WHITE);

        float x = selectedButton.getX();
        float y = selectedButton.getY();
        float w = selectedButton.getWidth();
        float h = selectedButton.getHeight();

        shapeRenderer.rect(x, y, w, h);

        shapeRenderer.end();
    }

    /**
     * Called when this screen becomes the current screen for a {@link com.badlogic.gdx.Game}.
     */
    @Override
    public void show() {
        // --- TAKE INPUT CONTROL EVERY TIME SCREEN IS SHOWN ---
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * Called when the screen should render itself.
     * Clears the screen with a dark grey color and updates/draws the UI stage.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.15f, 0.15f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();

        drawSelectionBorder();
    }

    /**
     * Called when the application is resized. This updates the viewport dimensions.
     *
     * @param width  The new width of the window.
     * @param height The new height of the window.
     */
    @Override
    public void resize(int width, int height) {
        if (stage != null) {
            stage.getViewport().update(width, height, true);
        }
    }

    /**
     * Called when the application is paused, usually when it loses focus.
     */
    @Override
    public void pause() {}

    /**
     * Called when the application is resumed from a paused state.
     */
    @Override
    public void resume() {}

    /**
     * Called when this screen is no longer the current screen for a {@link com.badlogic.gdx.Game}.
     */
    @Override
    public void hide() {}

    /**
     * Called when this screen should release all resources.
     * Disposes the stage and skin to prevent memory leaks.
     */
    @Override
    public void dispose() {
        if (stage != null) stage.dispose();
        if (skin != null) skin.dispose();
        shapeRenderer.dispose();
    }
}