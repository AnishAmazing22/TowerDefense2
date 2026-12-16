package com.example.towerdefense2;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Monster {
    private String type;
    private int health;
    private double speed;

    private ImageView image;

    public Monster(String type, int health, double startingX, double startingY, double speed) {
        this.type = type;
        this.health = health;

        Image image = new Image(
                getClass().getResource("/images/"+type+".png").toExternalForm()
        );

        this.image = new ImageView(image);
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

    public boolean move(double nextX, double nextY){
        if(nextX==image.getLayoutX()&&nextY==image.getLayoutY())return false;
        image.setLayoutX(image.getLayoutX()+(speed*(nextX-image.getLayoutX())));
        image.setLayoutY(image.getLayoutY()+(speed*(nextY-image.getLayoutY())));
        return true;
    }


}
