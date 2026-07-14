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
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.transit_trouble.GameEngine;

/**
 * Represents the "Saved Games" menu screen in the application.
 * This screen displays the available save slots and allows the user
 * to select and load a previously saved game state.
 */
public class SavedGamesScreen implements Screen {

    /** The main game engine instance used for state management. */
    private GameEngine engine;

    /** The 2D scene graph containing all the UI actors. */
    private Stage stage;

    /** The graphical skin defining the appearance of the UI elements. */
    private Skin skin;

    /** Button to load the selected game state. */
    private TextButton startButton;

    /** Button to navigate back to the main menu. */
    private TextButton backButton;

    /**
     * Constructs a new {@code SavedGamesScreen}.
     * Initializes the UI stage, sets up the viewport, loads the UI skin,
     * and constructs the layout using a table for the save slots.
     *
     * @param engine The main {@link GameEngine} instance.
     */
    public SavedGamesScreen(GameEngine engine) {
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
        Label titleLabel = new Label("Saved Games", skin);
        titleLabel.setFontScale(2.5f);

        TextButton save1Button = new TextButton("Save 1", skin);
        TextButton save2Button = new TextButton("Save 2", skin);
        TextButton save3Button = new TextButton("Save 3", skin);

        // Scale up button texts for better readability
        save1Button.getLabel().setFontScale(1.5f);
        save2Button.getLabel().setFontScale(1.5f);
        save3Button.getLabel().setFontScale(1.5f);

        startButton = new TextButton("Start", skin);
        backButton = new TextButton("Back to Menu", skin);

        startButton.getLabel().setFontScale(1.5f);
        backButton.getLabel().setFontScale(1.5f);

        // Add event listener to handle loading the saved game
        startButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.setScreen(GameEngine.ScreenType.GAME);
            }
        });

        // Add event listener to handle navigation back to the main menu
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                engine.setScreen(GameEngine.ScreenType.MENU);
            }
        });

        // Arrange the UI elements within the table
        table.add(titleLabel).colspan(3).padBottom(50).row();

        table.add(save1Button).pad(20).width(300).height(200);
        table.add(save2Button).pad(20).width(300).height(200);
        table.add(save3Button).pad(20).width(300).height(200).row();

        table.add(startButton).colspan(3).padTop(40).padBottom(15).width(250).height(60).row();
        table.add(backButton).colspan(3).padBottom(10).width(250).height(60);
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

        if (stage != null) {
            stage.act(delta);
            stage.draw();
        }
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
    }
}