import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import models.Entity;
import models.creatures.Rat;

public class EntityTest {

    @Test
    void differentBaseEvasions () {
        Rat a = new Rat("Goopey");
        Entity b = new Entity("cosa") {};
        assertEquals(a.getBaseEvasion(), b.getBaseEvasion());
    }
    @Test
    void correctRatBaseEvasion () {
        Rat a = new Rat("Goopey");
        assertEquals(0.20, a.getBaseEvasion());
    }
    
}
