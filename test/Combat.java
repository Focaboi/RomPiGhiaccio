import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import combat.CombatManager;
import models.Entity;
import models.adventurers.Mage;
import models.creatures.Rat;

public class Combat {

    @org.junit.jupiter.api.Test 
    void fullCombat() { // testa una sconfitta ovvia contro un nemico con stats migliori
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

    //input
    @Test
    void nullParty() {
        List<Entity> environment = new ArrayList<>();
        environment.add(new Rat("Glub Tubbas Wepple"));
        environment.add(new Rat("Goopey", 10));
        CombatManager sistem = new CombatManager();
        assertThrows(IllegalArgumentException.class, () -> sistem.combat(null, environment));
    }
    @Test
    void nullEnv() {
        List<Entity> party = new ArrayList<>();
        party.add(new Rat("Glub Tubbas Wepple"));
        party.add(new Rat("Goopey", 10));
        CombatManager sistem = new CombatManager();
        assertThrows(IllegalArgumentException.class, () -> sistem.combat(party, null));
    }
    @Test
    void combatOnEmptyParty() {
        List<Entity> environment = new ArrayList<>();
        List<Entity> party = new ArrayList<>();
        environment.add(new Rat("Glub Tubbas Wepple"));
        environment.add(new Rat("Goopey", 10));
        CombatManager sistem = new CombatManager();
        assertThrows(IllegalArgumentException.class, () -> sistem.combat(party, environment));
    }
    @Test
    void combatOnEmptyEnv() {
        List<Entity> party = new ArrayList<>();
        List<Entity> environment = new ArrayList<>();
        party.add(new Mage("Rudeus"));
        CombatManager sistem = new CombatManager();
        assertThrows(IllegalArgumentException.class, () -> sistem.combat(party, environment));
    }

    //primo metodo parametrizzato che accorpa tutti i 4 precedenti, comodo per grosse quantità di dati semplici, pessimo per piccoli test pregni di logica
    static List<Arguments> invalidSides() {
        List<Entity> valid = List.of(new Rat ("Goopey", 10));
        List<Entity> empty = List.of();
        return List.of(Arguments.of(null, valid),Arguments.of(valid, null), Arguments.of (empty, valid), Arguments.of(valid, empty));
    }

    @ParameterizedTest
    @MethodSource("invalidSides")
    void combatInvalidSides(List<Entity> party, List<Entity> environment) {
        CombatManager sistem = new CombatManager();
        assertThrows(IllegalArgumentException.class, () -> sistem.combat(party, environment));
    }
}
