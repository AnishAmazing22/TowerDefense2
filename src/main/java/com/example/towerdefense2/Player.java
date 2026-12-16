package com.example.towerdefense2;

import java.util.ArrayList;

public class Player {

    private int money;
    private int health;

    private ArrayList<Tower> towers;
    private ArrayList<Potion> potions;

    private double moneyMultiplier = 1.0;
    private static final int MAX_HEALTH = 100;

    public Player() {
        money = 200;
        health = 100;

        towers = new ArrayList<>();
        potions = new ArrayList<>();
    }

    public int getMoney() {
        return money;
    }

    public int getHealth() {
        return health;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public boolean spendMoney(int amount) {
        if (amount >= 0 && money >= amount) {
            money -= amount;
            return true;
        }

        return false;
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public boolean isDead() {
        return health <= 0;
    }

    public void addTower(Tower tower) {
        towers.add(tower);
    }

    public void addPotion(Potion potion) {
        potions.add(potion);
    }

    public ArrayList<Tower> getTowers() {
        return towers;
    }

    public ArrayList<Potion> getPotions() {
        return potions;
    }

    public Tower placeTower(int index, int x, int y) {
        Tower tower = towers.remove(index);
        tower.setPosition(x, y);

        return tower;
    }

    public Potion removePotion(int index) {
        return potions.remove(index);
    }

    public void increaseMoneyMultiplier(double amount) {
        moneyMultiplier += amount;
    }

    public double getMoneyMultiplier() {
        return moneyMultiplier;
    }

    public void heal(int amount) {
        health = Math.min(MAX_HEALTH, health + amount);
    }

    public void addKillMoney(int reward) {
        money += (int) Math.round(reward * moneyMultiplier);
    }

    // Use Damage Potion on a tower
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

    // Use Money Potion or Health Potion on the player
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