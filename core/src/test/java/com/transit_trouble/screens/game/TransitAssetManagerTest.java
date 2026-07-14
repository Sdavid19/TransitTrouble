package com.transit_trouble.screens.game;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransitAssetManagerTest {

    @Test
    void testGetByAsset() {
        AssetManager manager = mock(AssetManager.class);

        Texture texture = mock(Texture.class);

        when(manager.get(anyString(), eq(Texture.class))).thenReturn(texture);

        TransitAssetManager tam = new TransitAssetManager();

        assertDoesNotThrow(() -> tam.loadAll());
    }


    @Test
    void testIsLoaded() {
        TransitAssetManager tam = new TransitAssetManager();

        Asset asset = mock(Asset.class);

        boolean result = tam.isLoaded(asset);

        assertFalse(result);
    }

    @Test
    void testProgress() {
        TransitAssetManager tam = new TransitAssetManager();

        float progress = tam.getProgress();

        assertTrue(progress >= 0f && progress <= 1f);
    }

    @Test
    void testDispose() {
        TransitAssetManager tam = new TransitAssetManager();

        assertDoesNotThrow(tam::dispose);
    }
}