package com.example.towerdefense2;

import java.util.ArrayList;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class Shop {

    private ArrayList<Purchasable> items;

    /**
     * Creates shop
     */
    public Shop() {
        items = new ArrayList<>();

        items.add(new Tower("Archer Tower"));
        items.add(new Tower("Fire Tower"));
        items.add(new Potion("Damage Potion"));
        items.add(new Potion("Money Potion"));
        items.add(new Potion("Health Potion"));
    }

    /**
     * Gets shop items
     * @return available items
     */
    public ArrayList<Purchasable> getItems() {
        return items;
    }

    /**
     * Purchases item
     * @param index item index
     * @param player purchasing player
     * @return true if successful
     */
    public boolean buyItem(int index, Player player) {

        Purchasable item = items.get(index);

        if (!player.spendMoney(item.getPrice())) {
            return false;
        }

        if (item instanceof Tower) {
            player.addTower(new Tower(item.getName()));
        } else if (item instanceof Potion) {
            player.addPotion(new Potion(item.getName()));
        }

        return true;
    }

    /**
     * Displays shop
     * @param player current player
     * @return shop menu
     */
    public VBox renderShop(Player player) {

        VBox shopMenu = new VBox(10);

        Label title = new Label("SHOP");
        Label message = new Label("");

        shopMenu.getChildren().add(title);

        for (int i = 0; i < items.size(); i++) {

            final int index = i;
            Purchasable item = items.get(i);

            Button button = new Button(
                    item.getName() + " - $" + item.getPrice()
            );

            button.setPrefWidth(200);

            button.setOnAction(e -> {
                if (buyItem(index, player)) {
                    message.setText("Purchased " + item.getName());
                } else {
                    message.setText("Not enough money!");
                }
            });

            shopMenu.getChildren().add(button);
        }

        shopMenu.getChildren().add(message);

        return shopMenu;
    }
}