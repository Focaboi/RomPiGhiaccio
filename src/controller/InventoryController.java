package controller;

import interfaces.markers.InventoryEvent;
import models.adventurers.Hero;
import models.items.Item;

public class InventoryController {

    public InventoryEvent addItem(Hero hero, Item item) {
        return (hero.getInventory().addItem(item));
    }

    public InventoryEvent removeItem(Hero hero, Item item) {
        return (hero.getInventory().removeItem(item));
    }

    // public void showInventory(Hero hero) {}

    // public void showItem(Hero hero, Item item) {}

}
