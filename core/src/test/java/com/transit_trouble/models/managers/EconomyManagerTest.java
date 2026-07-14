package com.transit_trouble.models.managers;

import com.transit_trouble.managers.EconomyManager;
import com.transit_trouble.managers.GameManager;
import com.transit_trouble.managers.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EconomyManagerTest {

    private GameManager gm;
    private Player player;
    private EconomyManager economy;

    @BeforeEach
    void setUp() {
        gm = mock(GameManager.class, RETURNS_DEEP_STUBS);
        player = mock(Player.class);

        gm.player = player; // csak ha public, különben ezt el kell hagyni

        economy = new EconomyManager(gm);
    }

    @Test
    void hasEnoughBalance_returnsTrue_whenEnoughMoney() {
        when(player.getBalance()).thenReturn(100);

        assertTrue(economy.hasEnoughBalance(50));
    }

    @Test
    void removeFromBalance_reducesBalance_whenEnoughMoney() {
        when(player.getBalance()).thenReturn(100);

        economy.removeFromBalance(40);

        verify(player).setBalance(60);
    }
}