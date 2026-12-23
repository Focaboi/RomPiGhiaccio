package models.items;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import events.InvalidInventoryInteraction;
import events.InventoryInteraction;
import interfaces.markers.InventoryEvent;

public class Inventory {

    private static final double MAX_LOAD = 30000;

    private List<Item> items;
    private double currentLoad;

    public static double getMaxWeight() {
        return MAX_LOAD;
    }
    public double getLoad() {
        return currentLoad;
    }
    private void setLoad(double currentLoad) {
        this.currentLoad = currentLoad;
    }

    public List<Item> getItems () {
        return Collections.unmodifiableList(items);
    }
    
    public Inventory() {
        this.items = new ArrayList<>();
        setLoad(0);
    }

    public InventoryEvent addItem(Item item) {
        if (item == null) return new InvalidInventoryInteraction("oggetto nullo");
        if (item.getWeight() + getLoad() <= getMaxWeight()) {
            items.add(item);
            setLoad(currentLoad + item.getWeight());
            return new InventoryInteraction();
        } else return new InvalidInventoryInteraction("l'oggetto eccede i "+ MAX_LOAD/1000 + " Kg");
    }

    public InventoryEvent removeItem(Item item) {
        if (items.remove(item)) {
            setLoad(currentLoad - item.getWeight()); // sfrutta il booleano e i cicli nativi del remove
            return new InventoryInteraction();
        } else return new InvalidInventoryInteraction("rimozione fallita");
    }
}
