package events;

import interfaces.markers.InventoryEvent;

public record InvalidInventoryInteraction(String message) implements InventoryEvent{}
