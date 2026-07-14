package com.transit_trouble.screens.game;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;

public class TransitAssetManager {

    private final AssetManager manager;

    public TransitAssetManager() {
        this.manager = new AssetManager();
    }

    public void loadAll() {
        for (Asset asset : Asset.values()) {
            manager.load(asset.getPath(), Texture.class);
        }
    }

    public void finishLoading() {
        manager.finishLoading();
    }

    public Texture get(Asset asset) {
        return manager.get(asset.getPath(), Texture.class);
    }

    public Texture getById(int id) {
        Asset asset = Asset.getById(id);
        if (asset == null) {
            return get(Asset.LOGO);
        }
        return get(asset);
    }

    public boolean isLoaded(Asset asset) {
        return manager.isLoaded(asset.getPath(), Texture.class);
    }

    public float getProgress() {
        return manager.getProgress();
    }

    public void dispose() {
        manager.dispose();
    }
}