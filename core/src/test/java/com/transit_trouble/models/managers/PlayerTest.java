package com.transit_trouble.models.managers;


import com.transit_trouble.managers.Player;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void defaultConstructorSetsStartingBalance() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getName());
        assertEquals(10000, player.getBalance());
    }

    @Test
    void constructorWithBalanceSetsCorrectly() {
        Player player = new Player("Bob", 5000);
        assertEquals("Bob", player.getName());
        assertEquals(5000, player.getBalance());
    }

    @Test
    void setBalanceUpdatesBalance() {
        Player player = new Player("Charlie");
        player.setBalance(2000);
        assertEquals(2000, player.getBalance());
    }

    @Test
    void getNameReturnsCorrectName() {
        Player player = new Player("Dora");
        assertEquals("Dora", player.getName());
    }
}
