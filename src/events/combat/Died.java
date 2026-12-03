package events.combat;

import java.util.List;

import interfaces.CombatEvent;
import models.Entity;

public record Died(List <Entity> entities) implements CombatEvent {
    public Died {
        if (entities == null) throw new IllegalArgumentException();
        entities = List.copyOf(entities);
    }
}
