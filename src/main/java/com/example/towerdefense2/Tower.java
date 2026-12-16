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

    /**
     * Creates tower
     * @param name tower type
     */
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

    /**
     * Gets price
     * @return tower price
     */
    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Gets name
     * @return tower name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Gets damage
     * @return attack damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Gets speed
     * @return attack speed
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Gets range
     * @return attack range
     */
    public int getRange() {
        return range;
    }

    /**
     * Gets level
     * @return tower level
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gets upgrade price
     * @return upgrade cost
     */
    public int getUpgradePrice() {
        return upgradePrice;
    }

    /**
     * Gets maximum level
     * @return maximum level
     */
    public int getMaxLevel() {
        return MAX_LEVEL;
    }

    /**
     * Sets speed
     * @param speed new speed
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * Sets damage
     * @param damage new damage
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }

    /**
     * Sets range
     * @param range new range
     */
    public void setRange(int range) {
        this.range = range;
    }

    /**
     * Sets position
     * @param x horizontal position
     * @param y vertical position
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;

        body.setX(x - 15);
        body.setY(y - 15);
    }

    /**
     * Gets position
     * @return tower coordinates
     */
    public int[] getPosition() {
        return new int[]{x, y};
    }

    /**
     * Upgrades tower
     * @param player purchasing player
     * @return true if successful
     */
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

    /**
     * Checks maximum level
     * @return true if max level
     */
    public boolean isMaxLevel() {
        return level >= MAX_LEVEL;
    }

    /**
     * Gets tower appearance
     * @return tower rectangle
     */
    public Rectangle renderTower() {
        return body;
    }
}