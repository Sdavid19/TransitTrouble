package com.transit_trouble.screens.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Align;
import com.transit_trouble.GameEngine;

/**
 * A játék megállításakor megjelenő dialógus ablak
 * Lehet a játékot folytatni, menteni és kilépni a főmenübe
 */
public class PauseMenu extends Dialog {

    private boolean active = false;
    private final Stage stage;
    private final GameEngine engine;

    public PauseMenu(Stage stage, Skin skin, GameEngine engine) {
        super("Game paused", skin);
        this.getTitleLabel().setStyle(new Label.LabelStyle(getTitleLabel().getStyle().font, Color.WHITE));
        this.stage = stage;
        this.engine = engine;

        setModal(true);
        setMovable(false);

        getTitleLabel().setAlignment(Align.center);
        getButtonTable
                ().defaults()
                .width(220)
                .height(40)
                .pad(10);

        button("Resume", "resume");
        getButtonTable().row();

        button("Back to menu", "menu");

        pack();
    }

    /**
     * Provides the input adapter to handle keyboard events for the pause menu.
     * Specifically listens for the ESCAPE key to toggle the pause state.
     * If the menu is not active, it opens the menu and pauses the game.
     * If the menu is already active, it closes the menu and resumes the game.
     *
     * @return An InputAdapter instance configured for the pause menu.
     */
    public InputAdapter getInputAdapter() {
        return new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {

                if (keycode == Input.Keys.ESCAPE) {
                    if (active) {
                        // Bugfix: Close the menu and resume the game if already active
                        hide();
                        active = false;
                        engine.gameManager.setTimeMultiplier(1.0f);
                    } else {
                        // Open the menu and pause the game
                        active = true;
                        show(stage);
                        engine.gameManager.setTimeMultiplier(0);
                    }
                    return true;
                }

                return false;
            }
        };
    }


    @Override
    protected void result(Object object) {

        String action = (String) object;

        if (action.equals("resume")) {
            hide();
            active = false;
            engine.gameManager.setTimeMultiplier(1.0f);
        }

        if (action.equals("save")) {
            System.out.println("Saving...");
            cancel();
        }

        if (action.equals("menu")) {
            engine.setScreen(GameEngine.ScreenType.MENU);
        }
    }

    public boolean isActive() {
        return active;
    }

}