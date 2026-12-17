package events.combat;

import enums.CombatOutcome;
import interfaces.markers.CombatEvent;

public record CombatEnded(CombatOutcome outcome) implements CombatEvent{

}
