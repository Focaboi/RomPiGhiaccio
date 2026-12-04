package events.combat;

import interfaces.markers.CombatEvent;
import models.Entity;

public record DamageDealt (Entity source, Entity target, int amount) implements CombatEvent {}
