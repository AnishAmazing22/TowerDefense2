package com.example.towerdefense2;

import java.util.ArrayList;

public class Player {

    private int money;
    private int health;

    private ArrayList<Tower> towers;
    private ArrayList<Potion> potions;

    private double moneyMultiplier = 1.0;
    private static final int MAX_HEALTH = 100;

    /**
     * Creates player
     */
    public Player() {
        money = 200;
        health = 100;

        towers = new ArrayList<>();
        potions = new ArrayList<>();
    }

    /**
     * Gets money
     * @return current money
     */
    public int getMoney() {
        return money;
    }

    /**
     * Gets health
     * @return current health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Adds money
     * @param amount money added
     */
    public void addMoney(int amount) {
        money += amount;
    }

    /**
     * Spends money
     * @param amount cost
     * @return true if successful
     */
    public boolean spendMoney(int amount) {
        if (amount >= 0 && money >= amount) {
            money -= amount;
            return true;
        }

        return false;
    }

    /**
     * Reduces health
     * @param damage damage amount
     */
    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    /**
     * Checks if player is dead
     * @return true if dead
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Adds tower
     * @param tower tower added
     */
    public void addTower(Tower tower) {
        towers.add(tower);
    }

    /**
     * Adds potion
     * @param potion potion added
     */
    public void addPotion(Potion potion) {
        potions.add(potion);
    }

    /**
     * Gets towers
     * @return tower inventory
     */
    public ArrayList<Tower> getTowers() {
        return towers;
    }

    /**
     * Gets potions
     * @return potion inventory
     */
    public ArrayList<Potion> getPotions() {
        return potions;
    }

    /**
     * Places tower
     * @param index inventory index
     * @param x tower x
     * @param y tower y
     * @return placed tower
     */
    public Tower placeTower(int index, int x, int y) {
        Tower tower = towers.remove(index);
        tower.setPosition(x, y);

        return tower;
    }

    /**
     * Removes potion
     * @param index potion index
     * @return removed potion
     */
    public Potion removePotion(int index) {
        return potions.remove(index);
    }

    /**
     * Increases money multiplier
     * @param amount multiplier increase
     */
    public void increaseMoneyMultiplier(double amount) {
        moneyMultiplier += amount;
    }

    /**
     * Gets money multiplier
     * @return current multiplier
     */
    public double getMoneyMultiplier() {
        return moneyMultiplier;
    }

    /**
     * Restores health
     * @param amount health restored
     */
    public void heal(int amount) {
        health = Math.min(MAX_HEALTH, health + amount);
    }

    /**
     * Adds kill reward
     * @param reward base reward
     */
    public void addKillMoney(int reward) {
        money += (int) Math.round(reward * moneyMultiplier);
    }

    /**
     * Uses potion on tower
     * @param index potion index
     * @param tower target tower
     * @return true if successful
     */
    public boolean usePotion(int index, Tower tower) {

        if (index < 0 || index >= potions.size()) {
            return false;
        }

        Potion potion = potions.get(index);

        if (potion.effect(tower)) {
            potions.remove(index);
            return true;
        }

        return false;
    }

    /**
     * Uses potion on player
     * @param index potion index
     * @return true if successful
     */
    public boolean usePotion(int index) {

        if (index < 0 || index >= potions.size()) {
            return false;
        }

        Potion potion = potions.get(index);

        if (potion.effect(this)) {
            potions.remove(index);
            return true;
        }

        return false;
    }
}