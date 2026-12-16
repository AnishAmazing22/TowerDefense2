package com.example.towerdefense2;

public class Potion implements Purchasable {

    private String name;
    private int price;

    /**
     * Creates potion
     * @param name potion type
     */
    public Potion(String name) {
        this.name = name;

        if (name.equals("Damage Potion")) {
            price = 50;
        } else if (name.equals("Money Potion")) {
            price = 100;
        } else if (name.equals("Health Potion")) {
            price = 75;
        } else {
            throw new IllegalArgumentException("Invalid potion type");
        }
    }

    /**
     * Gets name
     * @return potion name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Gets price
     * @return potion price
     */
    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Applies potion to tower
     * @param tower target tower
     * @return true if successful
     */
    public boolean effect(Tower tower) {
        if (name.equals("Damage Potion")) {
            tower.setDamage(tower.getDamage() + 10);
            return true;
        }

        return false;
    }

    /**
     * Applies potion to player
     * @param player target player
     * @return true if successful
     */
    public boolean effect(Player player) {
        if (name.equals("Money Potion")) {
            player.increaseMoneyMultiplier(0.2);
            return true;

        } else if (name.equals("Health Potion")) {
            player.heal(25);
            return true;
        }

        return false;
    }
}