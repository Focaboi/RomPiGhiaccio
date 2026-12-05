package events.combat;

import interfaces.markers.CombatEvent;
import models.Entity;

public record Escaped (Entity entity) implements CombatEvent {
    public Escaped {
        if (entity == null) throw new IllegalArgumentException("Entity cannot be null");
    }
}
