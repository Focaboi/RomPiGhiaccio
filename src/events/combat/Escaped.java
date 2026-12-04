package events.combat;

import java.util.List;

import interfaces.markers.CombatEvent;
import models.Entity;

public record Escaped (List <Entity> entities) implements CombatEvent {
    public Escaped {
        if (entities == null) throw new IllegalArgumentException();
        entities = List.copyOf(entities);
    }
}
