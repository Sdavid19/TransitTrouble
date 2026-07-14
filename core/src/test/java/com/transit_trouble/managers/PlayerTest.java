package com.transit_trouble.managers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void constructor_defaultBalance_andName() {
        Player p = new Player("John");
        assertEquals("John", p.getName());
        assertEquals(10000, p.getBalance());
    }

    @Test
    void constructor_customBalance() {
        Player p = new Player("John", 500);
        assertEquals(500, p.getBalance());
    }

    @Test
    void setBalance_overwritesValue() {
        Player p = new Player("Test");
        p.setBalance(200);
        assertEquals(200, p.getBalance());
    }
}