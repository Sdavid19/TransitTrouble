package com.transit_trouble;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.transit_trouble.managers.GameManager;
import com.transit_trouble.screens.GameScreen;
import com.transit_trouble.screens.MainMenuScreen;
import com.transit_trouble.screens.NewGameScreen;
import com.transit_trouble.screens.SavedGamesScreen;
import com.transit_trouble.screens.game.TransitAssetManager;

import java.util.EnumMap;

/**
 * The core entry point and main controller of the LibGDX application.
 * Extends the LibGDX {@link Game} class to manage global states, overarching systems,
 * asset loading, and the transitions between different application screens.
 */
public class GameEngine extends Game {

    /** The central manager coordinating all game logic, economy, and object lifecycles. */
    public GameManager gameManager;

    /** A map storing instantiated screens to allow state retention when switching back and forth. */
    private EnumMap<ScreenType, Screen> screens;

    /** The global asset manager responsible for loading and providing textures. */
    public final TransitAssetManager assetManager = new TransitAssetManager();

    /**
     * Defines the available screens/views within the application.
     */
    public enum ScreenType {
        GAME,
        MENU,
        SAVES,
        NEW
    }

    /**
     * Called when the application is first created.
     * Initializes the asset manager, the global game manager, the screen cache,
     * and sets the initial screen to the Main Menu.
     */
    @Override
    public void create() {
        // Load all required assets into memory
        assetManager.loadAll();
        assetManager.finishLoading();

        gameManager = new GameManager();
        screens = new EnumMap<>(ScreenType.class);

        setScreen(ScreenType.MENU);
    }

    /**
     * Switches the active screen to the specified type.
     * If the requested screen has not been created yet, it instantiates it and stores it in the cache.
     * Note: The previous screen is NOT disposed of during this transition. This design choice
     * allows screens (like the GameScreen) to retain their state and graphical representation
     * when the player temporarily switches to a menu and then returns.
     *
     * @param screenType The type of the screen to transition to.
     */
    public void setScreen(ScreenType screenType){
        // Retrieve the screen from memory cache, or create it if it doesn't exist
        Screen newScreen;
        if(screenType == ScreenType.GAME){
            newScreen = createScreen(screenType);
        } else {
            newScreen = screens.get(screenType);
            if (newScreen == null) {
                newScreen = createScreen(screenType);
                screens.put(screenType, newScreen);
            }
        }
        // Removed the previous oldScreen.dispose() call here!
        // This ensures screens keep their state (and graphics) when we switch back to them.

        super.setScreen(newScreen);
    }

    /**
     * Factory method to instantiate the appropriate concrete Screen class based on the given type.
     *
     * @param screenType The type of screen to create.
     * @return A newly instantiated {@link Screen} object.
     */
    private Screen createScreen(ScreenType screenType){
        return switch(screenType){
            case GAME -> new GameScreen(this);
            case MENU -> new MainMenuScreen(this);
            case SAVES -> new SavedGamesScreen(this);
            case NEW -> new NewGameScreen(this);
        };
    }

    /**
     * Called when the application is shutting down.
     * Iterates through the screen cache and properly disposes of all loaded screens
     * and their associated resources (textures, stages, batches) to prevent memory leaks.
     */
    @Override
    public void dispose(){
        // Here we ensure everything is properly wiped from memory when the game is completely closed
        for(Screen s : screens.values()){
            if(s != null) s.dispose();
        }
        screens.clear();
    }
}