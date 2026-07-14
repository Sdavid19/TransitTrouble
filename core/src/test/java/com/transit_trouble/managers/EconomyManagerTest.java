package com.transit_trouble.managers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EconomyManagerTest {
    private EconomyManager economyManager;
    private GameManager gm;
    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("TestPlayer");
        gm = new GameManager();
        gm.player = player;

        economyManager = new EconomyManager(gm);
    }

    @Test
    void hasEnoughBalance_true_whenEnoughMoney() {
        player.setBalance(100);

        assertTrue(economyManager.hasEnoughBalance(50));
    }

    @Test
    void hasEnoughBalance_true_whenExactMoney() {
        player.setBalance(50);

        assertTrue(economyManager.hasEnoughBalance(50));
    }

    @Test
    void hasEnoughBalance_false_whenNotEnough() {
        player.setBalance(30);

        assertFalse(economyManager.hasEnoughBalance(50));
    }

    @Test
    void removeFromBalance_decreasesBalance_whenEnoughMoney() {
        player.setBalance(100);

        economyManager.removeFromBalance(40);

        assertEquals(60, player.getBalance());
    }

    @Test
    void removeFromBalance_setsZero_whenNotEnough() {
        player.setBalance(30);

        economyManager.removeFromBalance(50);

        assertEquals(0, player.getBalance());
    }

    @Test
    void removeFromBalance_worksWithExactAmount() {
        player.setBalance(50);

        economyManager.removeFromBalance(50);

        assertEquals(0, player.getBalance());
    }

    @Test
    void addToBalance_increasesBalance() {
        player.setBalance(20);

        economyManager.addToBalance(30);

        assertEquals(50, player.getBalance());
    }

    @Test
    void addToBalance_fromZero() {
        player.setBalance(0);

        economyManager.addToBalance(10);

        assertEquals(10, player.getBalance());
    }

    @Test
    void addToBalance_multipleAdds() {
        player.setBalance(10);

        economyManager.addToBalance(5);
        economyManager.addToBalance(15);

        assertEquals(30, player.getBalance());
    }

    @Test
    void hasEnoughBalance_zeroBalanceAndZeroAmount() {
        player.setBalance(0);
        assertTrue(economyManager.hasEnoughBalance(0));
    }

    @Test
    void addToBalance_negativeAmount() {
        player.setBalance(50);

        economyManager.addToBalance(-10);

        assertEquals(40, player.getBalance());
    }
}