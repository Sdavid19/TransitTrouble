package com.transit_trouble.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTimerTest {

    @Test
    void timer_shouldTrackElapsedTime_andFormatIt() {
        GameTimer timer = new GameTimer();

        timer.start();

        timer.update(1.5f, 1.0f);
        timer.update(1.0f, 1.0f);

        long seconds = timer.elapsedSeconds();
        assertTrue(seconds >= 2);

        String formatted = timer.getFormattedTime();
        assertNotNull(formatted);
        assertTrue(formatted.contains(":"));
    }
}