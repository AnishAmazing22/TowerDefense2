
package com.example.towerdefense2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.geometry.Insets;

import java.util.ArrayList;

public class Runner extends Application {

    private final int cols = 10, rows = 6, pathLength = 21;

    private ArrayList<int[]> path = new ArrayList<>();

    private Player player;
    private Shop shop;

    // Towers placed on the battlefield
    private ArrayList<Tower> placedTowers = new ArrayList<>();
    private ArrayList<int[]> towerPositions = new ArrayList<>();

    // Selected items
    private Tower selectedTower;
    private int selectedInventoryIndex = -1;
    private int selectedPotionIndex = -1;

    // Game interface
    private Label moneyLabel = new Label();
    private Label healthLabel = new Label();
    private Label message = new Label();

    private VBox inventory = new VBox(5);
    private VBox upgradeMenu = new VBox(5);

    private Timeline incomeTimer;

    @Override
    public void start(Stage stage) {

        Pane pane = new Pane();
        pane.setMinSize(0, 0);

        path = genPath(pathLength);

        player = new Player();
        shop = new Shop();

        BorderPane root = new BorderPane();

        // Battlefield
        root.setCenter(pane);

        // Money and health display
        HBox stats = new HBox(30);
        stats.setPadding(new Insets(15));

        moneyLabel.setStyle(
                "-fx-font-size: 20px; -fx-text-fill: green;"
        );

        healthLabel.setStyle(
                "-fx-font-size: 20px; -fx-text-fill: red;"
        );

        stats.getChildren().addAll(
                moneyLabel,
                healthLabel
        );

        root.setTop(stats);

        // Shop
        VBox shopMenu = shop.renderShop(player);

        // Update the inventory after purchasing
        for (Node node : shopMenu.getChildren()) {

            if (node instanceof Button button) {

                button.addEventHandler(
                        javafx.event.ActionEvent.ACTION,
                        e -> javafx.application.Platform.runLater(
                                this::refreshUI
                        )
                );
            }
        }

        // Shop and upgrade menu
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(230);

        sidebar.getChildren().addAll(
                shopMenu,
                upgradeMenu
        );

        root.setRight(sidebar);

        // Inventory
        VBox bottom = new VBox(10);
        bottom.setPadding(new Insets(15));

        bottom.getChildren().addAll(
                inventory,
                message
        );

        root.setBottom(bottom);

        // Resize battlefield
        pane.widthProperty().addListener(
                (o, a, b) -> draw(pane)
        );

        pane.heightProperty().addListener(
                (o, a, b) -> draw(pane)
        );

        // Automatic income
        incomeTimer = new Timeline(
                new KeyFrame(Duration.seconds(5), e -> {

                    player.addMoney(10);
                    updateStats();

                })
        );

        incomeTimer.setCycleCount(Timeline.INDEFINITE);

        // Display game
        stage.setScene(new Scene(root, 1100, 750));
        stage.setTitle("Tower Defense");

        stage.setOnCloseRequest(e -> incomeTimer.stop());

        stage.show();

        draw(pane);
        refreshUI();

        incomeTimer.play();
    }

    // Update money and health
    private void updateStats() {

        moneyLabel.setText(
                "Money: $" + player.getMoney()
        );

        healthLabel.setText(
                "Health: " + player.getHealth()
        );
    }

    // Update entire interface
    private void refreshUI() {

        updateStats();
        renderInventory();
        renderUpgradeMenu();
    }

    // Draw battlefield
    private void draw(Pane pane) {

        pane.getChildren().clear();

        double s = Math.min(
                pane.getWidth() / cols,
                pane.getHeight() / rows
        );

        if (s <= 0) return;

        double x = (pane.getWidth() - cols * s) / 2;
        double y = (pane.getHeight() - rows * s) / 2;

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {

                Rectangle sq = new Rectangle(
                        x + c * s,
                        y + r * s,
                        s,
                        s
                );

                if (onPath(r, c)) {
                    sq.setFill(Color.rgb(239, 205, 145));
                } else {
                    sq.setFill(Color.rgb(105, 155, 90));
                }

                sq.setStroke(Color.TRANSPARENT);

                final int row = r;
                final int col = c;

                // Click tile to place tower
                sq.setOnMouseClicked(e -> {

                    if (onPath(row, col)) {

                        message.setText(
                                "Cannot place towers on the path!"
                        );

                        return;
                    }

                    if (towerExists(row, col)) {

                        message.setText("Tile is occupied!");

                        return;
                    }

                    if (selectedInventoryIndex < 0 ||
                            selectedInventoryIndex >=
                                    player.getTowers().size()) {

                        message.setText(
                                "Select a tower from inventory first!"
                        );

                        return;
                    }

                    Tower tower = player.placeTower(
                            selectedInventoryIndex,
                            (int)(x + col * s + s / 2),
                            (int)(y + row * s + s / 2)
                    );

                    placedTowers.add(tower);

                    towerPositions.add(
                            new int[]{row, col}
                    );

                    selectedInventoryIndex = -1;
                    selectedTower = tower;

                    message.setText(
                            tower.getName() + " placed!"
                    );

                    draw(pane);
                    refreshUI();
                });

                pane.getChildren().add(sq);
            }
        }

        // Display placed towers
        for (int i = 0; i < placedTowers.size(); i++) {

            Tower tower = placedTowers.get(i);
            int[] position = towerPositions.get(i);

            int row = position[0];
            int col = position[1];

            tower.setPosition(
                    (int)(x + col * s + s / 2),
                    (int)(y + row * s + s / 2)
            );

            Rectangle body = tower.renderTower();

            // Click an existing tower
            body.setOnMouseClicked(e -> {

                e.consume();

                selectedTower = tower;
                selectedInventoryIndex = -1;

                // Apply selected damage potion
                if (selectedPotionIndex >= 0 &&
                        selectedPotionIndex <
                                player.getPotions().size()) {

                    if (player.usePotion(
                            selectedPotionIndex, tower)) {

                        message.setText(
                                "Damage Potion applied!"
                        );
                    }

                    selectedPotionIndex = -1;

                } else {

                    message.setText(
                            tower.getName() + " selected!"
                    );
                }

                refreshUI();
            });

            pane.getChildren().add(body);
        }
    }

    // Check whether a tile already has a tower
    private boolean towerExists(int row, int col) {

        for (int[] position : towerPositions) {

            if (position[0] == row &&
                    position[1] == col) {

                return true;
            }
        }

        return false;
    }

    // Display player inventory
    private void renderInventory() {

        inventory.getChildren().clear();

        inventory.getChildren().add(
                new Label("INVENTORY")
        );

        FlowPane towerRow = new FlowPane(5, 5);
        FlowPane potionRow = new FlowPane(5, 5);

        // Display purchased towers
        for (int i = 0; i < player.getTowers().size(); i++) {

            final int index = i;

            Tower tower = player.getTowers().get(i);

            Button button = new Button(
                    tower.getName()
            );

            button.setOnAction(e -> {

                selectedInventoryIndex = index;
                selectedPotionIndex = -1;

                message.setText(
                        "Click a grass tile to place "
                                + tower.getName()
                );
            });

            towerRow.getChildren().add(button);
        }

        // Display purchased potions
        for (int i = 0; i < player.getPotions().size(); i++) {

            final int index = i;

            Potion potion = player.getPotions().get(i);

            Button button = new Button(
                    potion.getName()
            );

            button.setOnAction(e -> {

                selectedInventoryIndex = -1;

                if (potion.getName().equals("Damage Potion")) {

                    selectedPotionIndex = index;

                    message.setText(
                            "Click a placed tower to increase damage!"
                    );

                } else {

                    selectedPotionIndex = -1;

                    if (player.usePotion(index)) {

                        message.setText(
                                potion.getName() + " used!"
                        );
                    }

                    refreshUI();
                }
            });

            potionRow.getChildren().add(button);
        }

        if (player.getTowers().isEmpty()) {
            towerRow.getChildren().add(
                    new Label("No towers")
            );
        }

        if (player.getPotions().isEmpty()) {
            potionRow.getChildren().add(
                    new Label("No potions")
            );
        }

        inventory.getChildren().addAll(
                new Label("Towers:"),
                towerRow,
                new Label("Potions:"),
                potionRow
        );
    }

    // Display selected tower and upgrade button
    private void renderUpgradeMenu() {

        upgradeMenu.getChildren().clear();

        if (selectedTower == null) {

            upgradeMenu.getChildren().add(
                    new Label("Select a placed tower")
            );

            return;
        }

        Label title = new Label("TOWER UPGRADES");

        Label name = new Label(
                selectedTower.getName()
        );

        Label level = new Label(
                "Level: " + selectedTower.getLevel()
        );

        Label damage = new Label(
                "Damage: " + selectedTower.getDamage()
        );

        Label speed = new Label(
                "Speed: " + selectedTower.getSpeed()
        );

        Label range = new Label(
                "Range: " + selectedTower.getRange()
        );

        Button upgradeButton = new Button(
                "Upgrade: $" +
                        selectedTower.getUpgradePrice()
        );

        if (selectedTower.isMaxLevel()) {

            upgradeButton.setText("MAX LEVEL");
            upgradeButton.setDisable(true);
        }

        upgradeButton.setOnAction(e -> {

            if (selectedTower.upgrade(player)) {

                message.setText("Tower upgraded!");

            } else {

                message.setText(
                        "Not enough money or maximum level!"
                );
            }

            refreshUI();
        });

        upgradeMenu.getChildren().addAll(
                title,
                name,
                level,
                damage,
                speed,
                range,
                upgradeButton
        );
    }

    // Original path checking
    private boolean onPath(int r, int c) {

        for (int[] p : path) {

            if (p[0] == r && p[1] == c)
                return true;
        }

        return false;
    }

    // Original path generation
    private ArrayList<int[]> genPath(int n) {

        if (n < 15 || n > rows * cols || n % 2 == 0)
            throw new IllegalArgumentException(
                    "Invalid path length"
            );

        ArrayList<int[]> p = new ArrayList<>();

        boolean[][] used = new boolean[rows][cols];

        p.add(new int[]{0, 0});
        used[0][0] = true;

        if (!search(0, 0, n, p, used, new int[]{500000}))
            throw new RuntimeException(
                    "Could not generate path"
            );

        return p;
    }

    // Original path search
    private boolean search(
            int r, int c, int n,
            ArrayList<int[]> p,
            boolean[][] used,
            int[] budget) {

        if (--budget[0] < 0)
            return false;

        if (r == rows - 1 && c == cols - 1)
            return p.size() == n;

        if (p.size() >= n)
            return false;

        int[][] dirs = {
                {-1, 0},
                {1, 0},
                {0, -1},
                {0, 1}
        };

        ArrayList<int[]> next = new ArrayList<>();

        for (int[] d : dirs) {

            int nr = r + d[0];
            int nc = c + d[1];

            if (nr < 0 || nr >= rows ||
                    nc < 0 || nc >= cols ||
                    used[nr][nc])
                continue;

            int count = 0;

            for (int[] q : p) {

                if (Math.abs(nr - q[0]) +
                        Math.abs(nc - q[1]) == 1)
                    count++;
            }

            int left = n - p.size() - 1;
            int dist = rows - 1 - nr + cols - 1 - nc;

            if (count == 1 &&
                    dist <= left &&
                    (left - dist) % 2 == 0) {

                next.add(new int[]{nr, nc});
            }
        }

        for (int i = next.size() - 1; i > 0; i--) {

            int j = (int)(Math.random() * (i + 1));

            int[] temp = next.get(i);

            next.set(i, next.get(j));
            next.set(j, temp);
        }

        for (int[] q : next) {

            used[q[0]][q[1]] = true;
            p.add(q);

            if (search(q[0], q[1], n, p, used, budget))
                return true;

            p.remove(p.size() - 1);

            used[q[0]][q[1]] = false;
        }

        return false;
    }

    @Override
    public void stop() {

        if (incomeTimer != null) {
            incomeTimer.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
