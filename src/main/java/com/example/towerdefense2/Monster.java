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

    public Monster(String type, int health, double startingX, double startingY, double speed) {
        this.type = type;
        this.health = health;
        this.speed = speed;

        String path = "images/" + type + ".jpg";

        System.out.println("Looking for: " + path);

        URL imageURL = getClass().getResource(path);

        System.out.println("Found image: " + imageURL);

        if (imageURL == null) {
            throw new RuntimeException("IMAGE NOT FOUND: " + path);
        }

        Image monsterImage = new Image(imageURL.toExternalForm());

        this.image = new ImageView(monsterImage);
        this.image.setFitWidth(60);
        this.image.setFitHeight(60);
        this.image.setPreserveRatio(true);
        this.image.setLayoutX(startingX);
        this.image.setLayoutY(startingY);
    }
    public void renderMonster(Pane gamePane) {
        gamePane.getChildren().add(image);
    }
    public void takeDamage(int damage) {
        health -= damage;

        if (health <= 0) {
            health = 0;
            image.setVisible(false);
        }
    }
    public int getHealth() {
        return health;
    }

    public String getType() {
        return type;
    }

    public ImageView getImageView() {
        return image;
    }

    public boolean move(double nextX, double nextY) {
        double currentX = image.getLayoutX();
        double currentY = image.getLayoutY();

        if (Math.abs(nextX - currentX) < 0.5 && Math.abs(nextY - currentY) < 0.5) {
            image.setLayoutX(nextX);
            image.setLayoutY(nextY);
            return false;
        }

        image.setLayoutX(currentX+speed*(nextX-currentX));
        image.setLayoutY(currentY+speed*(nextY-currentY));
        return true;
    }

    public void printPosition(){
        System.out.println("Position: " + image.getLayoutX() + ", " + image.getLayoutY());
    }


}
