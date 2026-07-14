package com.transit_trouble.screens.game;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.transit_trouble.controllers.GameController;
import com.transit_trouble.models.GameTimer;
import com.transit_trouble.models.facilities.Facility;
import com.transit_trouble.models.facilities.Industry;
import com.transit_trouble.models.facilities.types.Town;
import com.transit_trouble.models.vehicles.Vehicle;

public class InformationBox extends Table {

    private final Skin skin;
    private final GameController controller;
    private final GameTimer gameTimer;

    private Label balanceLabel;
    private Label statusLabel;
    private Label timerLabel;

    private TextButton sellButton;

    private boolean lockedStatus = false;

    public InformationBox(Skin skin, GameController controller, GameTimer gameTimer, float[] timeScales) {
        this.skin = skin;
        this.controller = controller;
        this.gameTimer = gameTimer;

        setBackground(skin.newDrawable("white", 0.5f, 0.5f, 0.5f, 1f));

        addPlayerName(controller.getPlayer().getName());
        addPlayerBalance(controller.getPlayer().getBalance());
        addSellButton();
        addStatusLabel();
        addTimerLabel();
        addTimeButtons(timeScales);

        showVehicleInfo(null);
    }

    private void addPlayerName(String playerName) {
        Label nameLabel = new Label(playerName, skin);
        add(nameLabel).left().padLeft(20);
    }

    private void addPlayerBalance(Integer balance) {
        balanceLabel = new Label("$" + balance, skin);
        add(balanceLabel).left().padLeft(25);
    }

    private void addStatusLabel() {
        statusLabel = new Label("No vehicle selected", skin);
        statusLabel.setColor(0.8f, 0.8f, 0.8f, 1f);

        add(statusLabel)
                .expandX()
                .center()
                .padLeft(20);
    }

    private void addSellButton() {
        sellButton = new TextButton("Sell (20$)", skin);
        sellButton.setVisible(false);

        sellButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Vehicle selected = controller.getSelectedVehicle();
                if (selected != null) {
                    controller.sellVehicle(selected);
                    showVehicleInfo(null);
                }
            }
        });

        add(sellButton).padLeft(25).width(100).height(42);
    }

    private void addTimerLabel() {
        timerLabel = new Label("00:00", skin);
        add(timerLabel).right().padRight(15);
    }

    private void addTimeButtons(float[] timeScales) {

        Table timeTable = new Table();

        TextButton pauseBtn = new TextButton("||", skin);
        pauseBtn.addListener(new ChangeListener() {
            public void changed(ChangeEvent event, Actor actor) {
                controller.setTimeMultiplier(0);
            }
        });

        TextButton x1Btn = new TextButton("x1", skin);
        x1Btn.addListener(new ChangeListener() {
            public void changed(ChangeEvent event, Actor actor) {
                controller.setTimeMultiplier(1f);
            }
        });

        pauseBtn.pad(10);
        x1Btn.pad(10);

        timeTable.add(pauseBtn).padRight(8);
        timeTable.add(x1Btn).padRight(12);

        for (float scale : timeScales) {
            TextButton btn = new TextButton("x" + scale, skin);
            btn.pad(10);
            btn.addListener(new ChangeListener() {
                public void changed(ChangeEvent event, Actor actor) {
                    controller.setTimeMultiplier(scale);
                }
            });
            timeTable.add(btn).padRight(8);
        }

        add(timeTable).right().padRight(20);
    }

    public void showFacilityInfo(Facility f) {

        statusLabel.clearActions();

        if (f != null) {

            lockedStatus = true;

            String text = "";

            if (f instanceof Industry i) {

                String storedInput = i.getStoredInput().entrySet().stream()
                        .map(e -> e.getKey() + ": " + e.getValue())
                        .reduce((a, b) -> a + ", " + b)
                        .orElse("none");

                String consumes = String.join(", ",
                        i.getConsumes().stream().map(Object::toString).toList());

                text =
                        "Produces: " + i.getProduces() +
                                " | Productivity: " + i.getProductivity() +
                                " | Stored Input: [" + storedInput + "]" +
                                " | Stored Output: " + i.getStoredOutput() +
                                " | Consumes: [" + consumes + "]";
            }
            else if (f instanceof Town t) {

                String acceptedGoods = String.join(", ",
                        t.getAcceptedGoods().stream().map(Object::toString).toList());

                text =
                        "Passenger Demand: " + t.getPassengerDemand() +
                                " | Waiting Passengers: " + t.getWaitingPassengers() +
                                " | Accepted Goods: [" + acceptedGoods + "]";
            }

            statusLabel.setText(text);
            statusLabel.setColor(0.4f, 0.8f, 1f, 1f);

            sellButton.setVisible(false);

        } else {

            lockedStatus = false;

            statusLabel.setText("");
            statusLabel.setColor(0.8f, 0.8f, 0.8f, 1f);

            startFadeOut();
        }
    }

    public void showVehicleInfo(Vehicle vehicle) {

        statusLabel.clearActions();

        if (vehicle != null) {

            lockedStatus = true;

            String name = vehicle.getAsset() != null
                    ? vehicle.getAsset().toString()
                    : "Vehicle";

            String text =
                    "Name: " + name +
                            " | Cargo: " + vehicle.getCargoType() +
                            " | Load: " + vehicle.getCurrentLoad() +
                            " | Speed: " + vehicle.getCurrentSpeed() + " km/h";

            statusLabel.setText(text);
            statusLabel.setColor(1f, 0.95f, 0.4f, 1f);

            sellButton.setVisible(true);

        } else {

            lockedStatus = false;

            statusLabel.setText("");
            statusLabel.setColor(0.8f, 0.8f, 0.8f, 1f);

            sellButton.setVisible(false);

            startFadeOut();
        }
    }

    private void startFadeOut() {

        statusLabel.getColor().a = 1f;

        statusLabel.addAction(Actions.sequence(
                Actions.delay(2.5f),
                Actions.fadeOut(1f)
        ));
    }

    public void updateBalance(int newBalance) {
        if (balanceLabel != null)
            balanceLabel.setText("$" + newBalance);
    }

    public void updateTimer() {
        if (timerLabel != null && gameTimer != null)
            timerLabel.setText(gameTimer.getFormattedTime());
    }

    public void setStatusText(String text) {

        statusLabel.clearActions();
        statusLabel.setText(text);
        statusLabel.getColor().a = 1f;

        if (!lockedStatus) {
            startFadeOut();
        }
    }

    public void updateVehicleLive(Vehicle v) {
        if (v == null) return;

        String text =
                "Name: " + v.getAsset() +
                        " | Cargo: " + v.getCargoType() +
                        " | Load: " + v.getCurrentLoad() +
                        " | Speed: " + v.getCurrentSpeed() + " km/h";

        statusLabel.setText(text);
    }

    public void updateFacilityLive(Facility f) {
        if (f == null) return;

        String text = "";

        if (f instanceof Industry i) {

            String storedInput = i.getStoredInput().entrySet().stream()
                    .map(e -> e.getKey() + ": " + e.getValue())
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("none");

            String consumes = String.join(", ",
                    i.getConsumes().stream().map(Object::toString).toList());

            text =
                    "Produces: " + i.getProduces() +
                            " | Productivity: " + i.getProductivity() +
                            " | Stored Input: [" + storedInput + "]" +
                            " | Stored Output: " + i.getStoredOutput() +
                            " | Consumes: [" + consumes + "]";
        }
        else if (f instanceof Town t) {

            String acceptedGoods = String.join(", ",
                    t.getAcceptedGoods().stream().map(Object::toString).toList());

            text =
                    "Passenger Demand: " + t.getPassengerDemand() +
                            " | Waiting Passengers: " + t.getWaitingPassengers() +
                            " | Accepted Goods: [" + acceptedGoods + "]";
        }

        statusLabel.setText(text);
    }
}