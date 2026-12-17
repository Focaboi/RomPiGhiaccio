import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import models.adventurers.Mage;

public class HeroSpawn { 
    // ARRANGE (GIVEN): crea oggetti del mio programma in una situazione specifica
    // ACT      (WHEN): invoca un metodo o prova a effettuare un'azione
    // ASSERT   (THEN): assertEquals(valore atteso, valore reale) per verificare che risponda come previsto

    //LIV
    @Test
    void spawnEroeUnderLivMin() {
        Mage a = new Mage("Rudeus", 0);
        assertEquals(1, a.getLiv());
    }
    
    @Test
    void spawnEroeOverLivMax() {
        Mage a = new Mage("Gandalf", 137);
        assertEquals(100, a.getLiv());
    }
    
    @Test
    void spawnEroeRightLiv() {
        Mage a = new Mage("Lebronius", 67);
        assertEquals(67, a.getLiv());
    }

    //HP
     @Test
    void liv1Hp() {
        Mage a = new Mage("Rudeus", 1, 0);
        assertEquals(a.hpCurve(a.getLiv()), a.getHp());
    }
    
    @Test
    void liv50Hp() {
        Mage a = new Mage("Gandalf", 50, 0);
        assertEquals(a.hpCurve(a.getLiv()), a.getHp());
    }
    
    @Test
    void liv100Hp() {
        Mage a = new Mage("Lebronius", 100, 0);
        assertEquals(a.hpCurve(a.getLiv()), a.getHp());
    }
}
