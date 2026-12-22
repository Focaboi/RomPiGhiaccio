import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import combat.CombatManager;
import models.Entity;
import models.creatures.Rat;

public class Combat {

    //input
    //primo metodo parametrizzato, comodo per grosse quantità di dati semplici, pessimo per piccoli test pregni di logica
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
