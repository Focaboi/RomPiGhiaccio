import java.util.ArrayList;
import java.util.List;

import combat.CombatManager;
import enums.EnemyTier;
import models.Entity;
import models.adventurers.Mage;
import models.creatures.Rat;

public class App {
    public static void main(String[] args) throws Exception {
        
        Mage a1 = new Mage("Rudeus", 5, 0);
        Rat a2 = new Rat("JeanPhilippe");
        Rat b1 = new Rat("Goopey", 1);
        Rat b2 = new Rat("glubTubbasWepple");
        b1.setTier(EnemyTier.SENTIENT);
        List<Entity> party = new ArrayList<>();
        List<Entity> environment = new ArrayList<>();
        party.add(a1); party.add(a2);
        environment.add(b1); environment.add(b2);
        CombatManager sistem = new CombatManager();
        System.out.println("il livello di "+ a1.getName() + " è: "+a1.getLiv());
        sistem.combat(party, environment);
        System.out.println(sistem.getEvents().getLast());
        System.out.println("il livello di "+ a1.getName() + " è: "+a1.getLiv());
    }
}