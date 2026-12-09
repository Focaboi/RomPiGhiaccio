import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import combat.CombatManager;
import models.Entity;
import models.adventurers.Mage;
import models.creatures.Rat;

public class Combat {

    @Test
    public void fullCombat() {
        Mage a = new Mage("Rudeus", 1);
        Rat b = new Rat("Goopey", 10);
        List<Entity> party = new ArrayList<>();
        List<Entity> environment = new ArrayList<>();
        party.add(a);
        environment.add(b);
        CombatManager sistem = new CombatManager();
        sistem.combat(party, environment);
        assertEquals(false, sistem.HasWon());
        System.out.println(sistem.getEvents().getLast());
    } 
}
