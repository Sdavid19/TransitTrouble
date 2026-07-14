package com.transit_trouble;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.EnumMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameEngineTest {

    @BeforeEach
    void setupGdxMock() {
        Graphics graphics = mock(Graphics.class);

        when(graphics.getWidth()).thenReturn(800);
        when(graphics.getHeight()).thenReturn(600);

        Gdx.graphics = graphics;
    }

    @Test
    void setScreen_withoutRealScreens_noCrash() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu = mock(Screen.class);
        Screen saves = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);

        map.put(GameEngine.ScreenType.MENU, menu);
        map.put(GameEngine.ScreenType.SAVES, saves);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.setScreen(GameEngine.ScreenType.MENU);

        assertEquals(menu, engine.getScreen());
    }

    @Test
    void setScreen_sameScreenTwice_keepsSameInstance() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);
        map.put(GameEngine.ScreenType.MENU, menu);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.setScreen(GameEngine.ScreenType.MENU);
        Screen first = engine.getScreen();

        engine.setScreen(GameEngine.ScreenType.MENU);
        Screen second = engine.getScreen();

        assertSame(first, second);
    }

    @Test
    void dispose_disposesAllScreens() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu = mock(Screen.class);
        Screen saves = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);
        map.put(GameEngine.ScreenType.MENU, menu);
        map.put(GameEngine.ScreenType.SAVES, saves);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.dispose();

        verify(menu).dispose();
        verify(saves).dispose();

        assertTrue(map.isEmpty());
    }

    @Test
    void dispose_handlesNullScreens() throws Exception {
        GameEngine engine = new GameEngine();

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);
        map.put(GameEngine.ScreenType.MENU, null);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        assertDoesNotThrow(engine::dispose);
    }

    @Test
    void setScreen_withEmptyMap_doesNotCrash() throws Exception {
        GameEngine engine = new GameEngine();

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        assertThrows(Exception.class, () ->
                engine.setScreen(GameEngine.ScreenType.MENU)
        );
    }

    @Test
    void setScreen_switchBetweenScreens() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu = mock(Screen.class);
        Screen saves = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);
        map.put(GameEngine.ScreenType.MENU, menu);
        map.put(GameEngine.ScreenType.SAVES, saves);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.setScreen(GameEngine.ScreenType.MENU);
        assertEquals(menu, engine.getScreen());

        engine.setScreen(GameEngine.ScreenType.SAVES);
        assertEquals(saves, engine.getScreen());
    }

    @Test
    void screensMap_overrideValue() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu1 = mock(Screen.class);
        Screen menu2 = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);

        map.put(GameEngine.ScreenType.MENU, menu1);
        map.put(GameEngine.ScreenType.MENU, menu2);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.setScreen(GameEngine.ScreenType.MENU);

        assertEquals(menu2, engine.getScreen());
    }

    @Test
    void dispose_emptyMap_noCrash() throws Exception {
        GameEngine engine = new GameEngine();

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        assertDoesNotThrow(engine::dispose);
        assertTrue(map.isEmpty());
    }

    @Test
    void dispose_thenReuseEngine() throws Exception {
        GameEngine engine = new GameEngine();

        Screen menu = mock(Screen.class);

        EnumMap<GameEngine.ScreenType, Screen> map =
                new EnumMap<>(GameEngine.ScreenType.class);
        map.put(GameEngine.ScreenType.MENU, menu);

        Field f = GameEngine.class.getDeclaredField("screens");
        f.setAccessible(true);
        f.set(engine, map);

        engine.dispose();

        EnumMap<GameEngine.ScreenType, Screen> newMap =
                new EnumMap<>(GameEngine.ScreenType.class);
        newMap.put(GameEngine.ScreenType.MENU, menu);

        f.set(engine, newMap);

        engine.setScreen(GameEngine.ScreenType.MENU);

        assertEquals(menu, engine.getScreen());
    }

    @Test
    void getScreen_initiallyNull() {
        GameEngine engine = new GameEngine();
        assertNull(engine.getScreen());
    }

    @Test
    void intersectionTrafficLight_setGetRemove() {
        var tile = new com.transit_trouble.models.tiles.RoadTile.IntersectionRoadTile(1, 2);

        assertNull(tile.getTrafficLight());

        var light = mock(com.transit_trouble.models.roadobject.TrafficLight.class);

        tile.setTrafficLight(light);
        assertEquals(light, tile.getTrafficLight());

        tile.removeTrafficLight();
        assertNull(tile.getTrafficLight());
    }

}