import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import models.adventurers.Mage;
import models.creatures.Rat;

public class Combat {

    //Damage
    @Test
    public void dannoCorretto() {
        Mage a = new Mage("Rudeus", 1);
        int hpIniziali = a.getHp();
        Rat b = new Rat("Goopey", 10);
        b.baseAttack(a);
        assertEquals(hpIniziali-b.getBaseDamage(), a.getHp());
    }

    
}
