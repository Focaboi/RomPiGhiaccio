import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import models.adventurers.Hero;
import models.adventurers.Mage;

public class TestBase { 
    // ARRANGE (GIVEN): crea oggetti del mio programma in una situazione specifica
    // ACT      (WHEN): invoca un metodo o prova a effettuare un'azione
    // ASSERT   (THEN): assertEquals(valore atteso, valore reale) per verificare che risponda come previsto

    @Test
    void spawnEroe() {
        Hero a = new Mage("Rudeus", 0);
        assertEquals(1, a.getLiv());
    }
}
