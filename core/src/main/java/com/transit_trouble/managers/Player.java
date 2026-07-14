package com.transit_trouble.managers;

/**
 * Represents the player in the game.
 * Stores player-specific data such as the player's name and current financial balance.
 */
public class Player {
    private final String name;
    private int balance;

    private final int STARTING_BALANCE = 10000;

    /**
     * Constructs a new player with the default starting balance.
     *
     * @param name The name of the player.
     */
    public Player(String name){
        this.balance = STARTING_BALANCE;
        this.name = name;
    }

    /**
     * Constructs a new player with a specific starting balance (e.g., for loaded games).
     *
     * @param name    The name of the player.
     * @param balance The starting balance.
     */
    public Player(String name, int balance){
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return this.name;
    }

    public int getBalance(){
        return this.balance;
    }

    public void setBalance(int balance){
        this.balance = balance;
    }

}