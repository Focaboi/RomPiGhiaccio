import java.util.ArrayList;
import java.util.List;

import combat.CombatManager;
import enums.EnemyTier;
import models.Entity;
import models.adventurers.Mage;
import models.creatures.Rat;

public class App {
    public static void main(String[] args) throws Exception {
        
        
        Mage a = new Mage("Rudeus", 2, 0);
        Rat b = new Rat("Goopey", 1);
        b.setTier(EnemyTier.SENTIENT);
        List<Entity> party = new ArrayList<>();
        List<Entity> environment = new ArrayList<>();
        party.add(a);
        environment.add(b);
        CombatManager sistem = new CombatManager();
        System.out.println("il livello di "+ a.getName() + " è: "+a.getLiv());
        sistem.combat(party, environment);
        System.out.println(sistem.getEvents().getLast());
        System.out.println("il livello di "+ a.getName() + " è: "+a.getLiv());
    }
}