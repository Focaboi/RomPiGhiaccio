import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import models.adventurers.Hero;
import models.adventurers.Mage;

public class HeroSpawn { 
    // ARRANGE (GIVEN): crea oggetti del mio programma in una situazione specifica
    // ACT      (WHEN): invoca un metodo o prova a effettuare un'azione
    // ASSERT   (THEN): assertEquals(valore atteso, valore reale) per verificare che risponda come previsto

    @Test
    void spawnEroeUnderLivMin() {
        Hero a = new Mage("Rudeus", 0);
        assertEquals(1, a.getLiv());
    }
    
    @Test
    void spawnEroeOverLivMax() {
        Hero a = new Mage("Gandalf", 137);
        assertEquals(100, a.getLiv());
    }

    @Test
    void spawnEroeRightLiv() {
        Hero a = new Mage("Lebronius", 67);
        assertEquals(67, a.getLiv());
    }
    

}
