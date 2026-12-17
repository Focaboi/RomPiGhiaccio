package events.combat;

import interfaces.markers.CombatEvent;
import models.Entity;

public record Died(Entity entity) implements CombatEvent {
    public Died {
         if (entity == null) throw new IllegalArgumentException("Entity cannot be null");
    }
}
