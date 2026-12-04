package events.combat;

import interfaces.markers.CombatEvent;
import models.Entity;

public record DamageEvaded (Entity evader, int amount) implements CombatEvent {}
