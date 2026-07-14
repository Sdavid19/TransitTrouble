package com.transit_trouble.screens.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.transit_trouble.controllers.GameController;
import com.transit_trouble.models.items.Item;
import com.transit_trouble.models.items.ItemType;
import com.transit_trouble.models.items.PlaceableRoadItem;
import com.transit_trouble.models.items.VehicleItem;

import java.util.ArrayList;

/**
 * A játékképernyő toolbox része
 * Mutatja a megvásárolható item-eket
 */
public class Toolbox extends Table {

    Skin skin;
    GameController controller;
    TransitAssetManager assetManager;

    private Item currentlySelectedItem;

    public Toolbox(Skin skin, GameController controller, TransitAssetManager assetManager) {
        this.skin = skin;
        this.controller = controller;
        this.currentlySelectedItem = null;
        this.assetManager = assetManager;

        top().left();
        setBackground(skin.newDrawable("white", 0.4f, 0.4f, 0.4f, 1f));

        Table content = new Table();
        content.top().left();

        Label toolBoxTitle = new Label("Toolbox", skin);
        content.add(toolBoxTitle).padTop(10).padBottom(10);
        content.row();

        setItems(content, controller.getAllItemsFromShop());

        add(content);
    }

    public void setSelectedItem(Item item) {
        this.currentlySelectedItem = item;
        refresh();
    }

    /**
     * Toolbox újratöltése változás esetán
     *
     */
    public void refresh() {
        clear();
        Table content = new Table();
        content.top().left();

        Label toolBoxTitle = new Label("Toolbox", skin);
        content.add(toolBoxTitle).padTop(10).padBottom(10);
        content.row();

        setItems(content, controller.getAllItemsFromShop());

        add(content);
    }

    /**
     * Sets the items inside the toolbox UI grouped by their ItemType.
     *
     * @param parent The parent UI table.
     * @param items  The complete list of shop items to display.
     */
    public void setItems(Table parent, ArrayList<Item> items){
        for(ItemType type : ItemType.values()){
            ArrayList<Item> typeItems = getItemsByType(items, type);

            if(!typeItems.isEmpty()){
                addTypeSection(parent, type, typeItems);
            }
        }
    }

    /**
     * Filters a list of items by a specific item type.
     *
     * @param items The list of all shop items.
     * @param type  The item type to filter by.
     * @return A filtered ArrayList containing only items of the specified type.
     */
    private ArrayList<Item> getItemsByType(ArrayList<Item> items, ItemType type){
        ArrayList<Item> typeItems = new ArrayList<>();
        for(Item item : items){
            if(item.getType() == type){
                typeItems.add(item);
            }
        }
        return typeItems;
    }

    /**
     * Adds a categorized section of items to the toolbox UI.
     *
     * @param parent The parent UI table.
     * @param type   The category type of the items.
     * @param items  The items to be rendered in this section.
     */
    private void addTypeSection(Table parent, ItemType type, ArrayList<Item> items){
        Label typeLabel = new Label(type.name(), skin);
        parent.add(typeLabel).left().padLeft(28).padBottom(10);
        parent.row();

        Table iconRow = createIconRows(items);
        parent.add(iconRow).left().padBottom(10);
        parent.row();
    }


    /**
     * Creates the icon buttons for the items. Supports both placeable tiles and vehicles.
     *
     * @param items The list of items to display as icons.
     * @return A Table containing the structured icon buttons.
     */
    private Table createIconRows(ArrayList<Item> items) {
        Table iconRow = new Table();
        iconRow.left();

        int itemsPerRow = 3;
        int counter = 0;

        for (Item item : items) {
            int iconId = 0;

            if (item instanceof PlaceableRoadItem) {
                iconId = ((PlaceableRoadItem) item).getTileId();
            } else if (item instanceof VehicleItem) {
                iconId = ((VehicleItem) item).getIconId();
            }

            //Tile id alapján textura lekérése
            Texture texture = this.assetManager.getById(iconId);

            Stack stack = new Stack();

            ImageButton.ImageButtonStyle style = new ImageButton.ImageButtonStyle();
            style.imageUp = new TextureRegionDrawable(texture);

            ImageButton btn = new ImageButton(style);
            btn.setSize(48, 48);

            stack.add(btn);

            if (item == currentlySelectedItem) {
                Texture selectedTex = this.assetManager.get(Asset.SELECTION);
                Image overlay = new Image(selectedTex);
                overlay.setSize(48, 48);
                overlay.setTouchable(Touchable.disabled);
                stack.add(overlay);
            }

            stack.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    if (currentlySelectedItem == item) {
                        currentlySelectedItem = null;
                        controller.deselectItem();
                    } else {
                        currentlySelectedItem = item;
                        controller.buyItem(item);
                    }
                    refresh();
                }
            });

            Table btnTable = new Table();
            btnTable.add(stack).size(48, 48);
            btnTable.row();
            btnTable.add(new Label(Integer.toString(item.getPrice()), skin)).center();

            iconRow.add(btnTable).padRight(28).padLeft(28).padBottom(20);
            counter++;
            if (counter % itemsPerRow == 0) iconRow.row();
        }

        return iconRow;
    }

    public InputAdapter getRotateItemInputAdapter() {
        return new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if(controller.getSelectedItemFromShop() != null) {
                    if(keycode == Input.Keys.D || keycode == Input.Keys.RIGHT) {
                        controller.changeRoadItemDirection(true);
                    }
                    if(keycode == Input.Keys.A || keycode == Input.Keys.LEFT) {
                        controller.changeRoadItemDirection(false);
                    }
                }
                return true;
            }
        };
    }
}