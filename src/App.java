import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import combat.CombatManager;
import models.Entity;
import models.adventurers.Mage;
import models.creatures.Rat;

public class App {
    public static void main(String[] args) throws Exception {
        
        
        Mage a = new Mage("Rudeus", 10, 0);
        Rat b = new Rat("Goopey", 1);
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