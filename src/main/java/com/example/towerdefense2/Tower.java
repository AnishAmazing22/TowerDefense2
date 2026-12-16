package com.example.towerdefense2;

import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;

public class Tower implements Purchasable {


    private String name;
    private int price;
    private int damage;
    private int speed;
    private int range;
    private int x;
    private int y;
    private int level;
    private int upgradePrice;

    private static final int MAX_LEVEL = 5;

    private Rectangle body;

    public Tower(String name) {
        this.name = name;

        body = new Rectangle(30, 30);

        if (name.equals("Archer Tower")) {
            price = 100;
            damage = 20;
            speed = 2;
            range = 200;

            body.setFill(Color.BLUE);

        } else if (name.equals("Fire Tower")) {
            price = 200;
            damage = 40;
            speed = 1;
            range = 150;

            body.setFill(Color.RED);

        } else {
            throw new IllegalArgumentException("Invalid tower type");
        }

        level = 1;
        upgradePrice = price / 2;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }

    public int getRange() {
        return range;
    }

    public int getLevel() {
        return level;
    }

    public int getUpgradePrice() {
        return upgradePrice;
    }

    public int getMaxLevel() {
        return MAX_LEVEL;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;

        body.setX(x - 15);
        body.setY(y - 15);
    }

    public int[] getPosition() {
        return new int[]{x, y};
    }

    public boolean upgrade(Player player) {

        // Check if the tower is at maximum level
        if (level >= MAX_LEVEL) {
            return false;
        }

        // Check if the player has enough money
        if (!player.spendMoney(upgradePrice)) {
            return false;
        }

        // Upgrade tower statistics
        level++;
        damage += 10;
        speed += 1;
        range += 20;

        // Increase the next upgrade price
        upgradePrice += 50 * level;

        // Change the tower's appearance
        body.setStroke(Color.GOLD);
        body.setStrokeWidth(level);

        return true;
    }

    public boolean isMaxLevel() {
        return level >= MAX_LEVEL;
    }

    public Rectangle renderTower() {
        return body;
    }
}