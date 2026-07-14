package com.transit_trouble.managers;

/**
 * Responsible for managing the game's economy and player finances.
 */
public class EconomyManager {
    private final GameManager gm;

    public EconomyManager(GameManager gm){
        this.gm = gm;
    }

    /**
     * Checks if the player has at least the specified amount of money.
     *
     * @param amount The required amount to check.
     * @return True if the player's balance is greater than or equal to the amount, false otherwise.
     */
    public boolean hasEnoughBalance(int amount){
        return gm.player.getBalance() >= amount;
    }

    /**
     * Deducts the specified amount from the player's balance.
     * If the player does not have enough funds, triggers bankruptcy.
     *
     * @param amount The amount to be deducted.
     */
    public void removeFromBalance(int amount){
        if (hasEnoughBalance(amount)){
            gm.player.setBalance(gm.player.getBalance() - amount);
        } else {
            bankruptPlayer();
        }
    }

    /**
     * Adds the specified amount of money to the player's balance.
     *
     * @param amount The amount of income to add.
     */
    public void addToBalance(int amount){
        gm.player.setBalance(gm.player.getBalance() + amount);
    }

    /**
     * Handles the logic when a player runs out of money.
     */
    private void bankruptPlayer(){
        gm.player.setBalance(0);
        System.out.println("You are bankrupt!");
    }
}