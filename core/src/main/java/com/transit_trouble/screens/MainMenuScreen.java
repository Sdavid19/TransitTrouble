package com.transit_trouble.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.transit_trouble.GameEngine;

/**
 * Represents the main menu screen of the application.
 * This is the first screen displayed when the game launches, providing options
 * to start a new game, view the game description/instructions, or exit the application.
 */
public class MainMenuScreen implements Screen {
    private final GameEngine gameEngine;

    private Texture logoTexture;
    private Image logoImage;

    private Stage stage;
    private Skin skin;

    private Table table;

    private TextButton newGameButton;
    //private TextButton loadGameButton;
    private TextButton aboutButton;
    private TextButton exitButton;

    private Texture descTexture;

    /**
     * Constructs the MainMenuScreen.
     * Initializes the UI stage, loads necessary textures (logo, description),
     * and sets up the layout and buttons.
     *
     * @param engine The main GameEngine instance used for screen transitions.
     */
    public MainMenuScreen(GameEngine engine) {
        this.gameEngine = engine;

        // --- BUILD UI IN THE CONSTRUCTOR ---
        stage = new Stage(new ScreenViewport());
        skin = new Skin(Gdx.files.internal("ui/uiskin.json"));
        logoTexture = new Texture(Gdx.files.internal("logo1.png"));
        logoImage = new Image(new TextureRegionDrawable(logoTexture));
        descTexture = new Texture(Gdx.files.internal("description.png"));

        createMainMenu();
    }

    /**
     * Called when this screen becomes the current screen for a {@link com.badlogic.gdx.Game}.
     * Ensures that the stage intercepts input events (clicks, key presses) immediately.
     */
    @Override
    public void show() {
        // --- TAKE INPUT CONTROL EVERY TIME SCREEN IS SHOWN ---
        Gdx.input.setInputProcessor(stage);
    }

    /**
     * Called when the screen should render itself.
     * Clears the screen and draws the UI stage.
     *
     * @param delta The time in seconds since the last render.
     */
    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
    }

    /**
     * Called when the application is resized. Updates the viewport dimensions.
     *
     * @param width  The new width of the window.
     * @param height The new height of the window.
     */
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    /**
     * Called when this screen should release all resources.
     * Disposes the stage, skin, and loaded textures to prevent memory leaks.
     */
    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
        logoTexture.dispose();
        descTexture.dispose();
    }

    /**
     * Helper method to initialize and arrange the main menu UI components.
     * Builds the buttons, sets up the layout table, and attaches click listeners
     * for navigation and displaying the help dialog.
     */
    private void createMainMenu(){

        newGameButton = new TextButton("Play", skin);
        newGameButton.pad(20);
        //loadGameButton = new TextButton("Load Game", skin);
        aboutButton = new TextButton("Description", skin);
        aboutButton.pad(20);
        exitButton = new TextButton("Exit", skin);
        exitButton.pad(20);


        table = new Table();
        table.setFillParent(true);

        float logoHeight = 300;
        float logoWidth = logoTexture.getWidth() * (logoHeight / logoTexture.getHeight());

        logoImage = new Image(logoTexture);
        logoImage.setWidth(300);

        logoImage.setScaling(Scaling.fit);
        logoImage.setSize(logoWidth, logoHeight);

        table.add(logoImage).width(logoWidth).height(logoHeight).pad(10).center();
        table.row();
        table.add(newGameButton).pad(10).width(300);
        table.row();
        //table.add(loadGameButton).pad(10).width(250);
        //table.row();
        Table buttonRow = new Table();
        buttonRow.add(aboutButton).pad(10).width(140);
        buttonRow.add(exitButton).pad(10).width(140);
        table.add(buttonRow).center();

        stage.addActor(table);

        newGameButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("New Game button clicked");
                gameEngine.setScreen(GameEngine.ScreenType.NEW);
            }
        });

        /*loadGameButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                System.out.println("Load Game button  clicked");
                gameEngine.setScreen(GameEngine.ScreenType.SAVES);
            }
        });*/

        aboutButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Dialog helpDialog = new Dialog("Description", skin);
                Image descImage = new Image(descTexture);

                descImage.setSize(descTexture.getWidth(), descTexture.getHeight());

                ScrollPane scrollPane = new ScrollPane(descImage, skin);
                scrollPane.setFadeScrollBars(false);

                helpDialog.getContentTable().add(scrollPane).width(1000).height(450);
                TextButton okButton = new TextButton("OK", skin);
                okButton.padLeft(20);
                okButton.padRight(20);
                okButton.padTop(10);
                okButton.padBottom(10);

                helpDialog.button(okButton).pad(10);
                helpDialog.show(stage);
            }
        });

        exitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }
}