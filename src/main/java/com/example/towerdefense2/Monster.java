package com.example.towerdefense2;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.net.URL;


public class Monster {
    private String type;
    private int health;
    private double speed;
    private ImageView image;
    private int pathIndex = 0;

    /**
     * Creates monster
     * @param type monster type
     * @param health starting health
     * @param startingX starting x
     * @param startingY starting y
     * @param speed movement speed
     */
    public Monster(String type, int health, double startingX, double startingY, double speed) {
        this.type = type;
        this.health = health;
        this.speed = speed;

        String path = "images/" + type + ".jpg";
        URL imageURL = getClass().getResource(path);

        if (imageURL == null) {
            throw new RuntimeException("IMAGE NOT FOUND: " + path);
        }

        Image monsterImage = new Image(imageURL.toExternalForm());

        image = new ImageView(monsterImage);
        image.setPreserveRatio(true);
        image.setLayoutX(startingX);
        image.setLayoutY(startingY);
    }

    /**
     * Displays monster
     * @param gamePane game display
     * @param size tile size
     */
    public void renderMonster(Pane gamePane, double size) {
        image.setFitWidth(size*0.8);
        image.setFitHeight(size*0.8);
        gamePane.getChildren().add(image);
    }



    /**
     * Reduces monster health
     * @param damage damage amount
     */
    public void takeDamage(int damage) {
        health -= damage;

        if (health <= 0) {
            health = 0;
            image.setVisible(false);
        }
    }



    /**
     * Moves monster toward target
     * @param nextX target x
     * @param nextY target y
     * @param tileSize tile size
     * @return true if still moving
     */
    public boolean move(double nextX, double nextY, double tileSize) {
        double currentX = image.getLayoutX();
        double currentY = image.getLayoutY();

        double dx = nextX-currentX;
        double dy = nextY-currentY;
        double distance = Math.sqrt(dx*dx+dy*dy);

        double step = speed*tileSize;

        if (distance <= step) {
            image.setLayoutX(nextX);
            image.setLayoutY(nextY);
            return false;
        }

        image.setLayoutX(currentX+(dx/distance)*step);
        image.setLayoutY(currentY+(dy/distance)*step);

        return true;
    }



    /**
     * Gets health
     * @return monster health
     */
    public int getHealth() { return health; }

    /**
     * Gets type
     * @return monster type
     */
    public String getType() { return type; }

    /**
     * Gets image
     * @return monster image
     */
    public ImageView getImageView() { return image; }

    /**
     * Gets path index
     * @return current path index
     */
    public int getPathIndex() { return pathIndex; }

    /**
     * Advances path index
     */
    public void nextPath() { pathIndex++; }



    /**
     * Gets monster position
     * @return center coordinates
     */
    public double[] getPosition() {
        return new double[]{
                image.getLayoutX() + image.getFitWidth()/2,
                image.getLayoutY() + image.getFitHeight()/2
        };
    }
}