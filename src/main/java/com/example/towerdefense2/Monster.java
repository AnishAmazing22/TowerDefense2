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

    public void renderMonster(Pane gamePane, double size) {
        image.setFitWidth(size*0.8);
        image.setFitHeight(size*0.8);
        gamePane.getChildren().add(image);
    }



    public void takeDamage(int damage) {
        health -= damage;

        if (health <= 0) {
            health = 0;
            image.setVisible(false);
        }
    }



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


    public int getHealth() { return health; }
    public String getType() { return type; }
    public ImageView getImageView() { return image; }
    public int getPathIndex() { return pathIndex; }
    public void nextPath() { pathIndex++; }



    public double[] getPosition() {
        return new double[]{
                image.getLayoutX() + image.getFitWidth()/2,
                image.getLayoutY() + image.getFitHeight()/2
        };
    }
}