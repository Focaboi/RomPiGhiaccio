package models.adventurers;

import models.stats.Affinities;
import models.stats.Attributes;

public class Mage extends Hero {
    
    private static final int DEFAULT_MAGE_STRENGTH = 0;
    private static final int DEFAULT_MAGE_DEXTERITY = 0;
    private static final int DEFAULT_MAGE_INTELLIGENCE = 2;
    private static final int DEFAULT_MAGE_NATURE = -1;
    private static final int DEFAULT_MAGE_SPIRIT = 0;
    private static final int DEFAULT_MAGE_COSMOS = 2;

    private static final int MAGE_BASE_HP = 40;

    @Override
    public int getBaseHpMax() {
        return MAGE_BASE_HP;
    }

    // Constructor chain
    public Mage (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super (name, liv, step, attributes, affinities);
    }
    public Mage (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_MAGE_STRENGTH, DEFAULT_MAGE_DEXTERITY, DEFAULT_MAGE_INTELLIGENCE),
            new Affinities(DEFAULT_MAGE_NATURE, DEFAULT_MAGE_SPIRIT, DEFAULT_MAGE_COSMOS));
    }
    public Mage (String name, int liv) {
        this(name, liv, getStepHeroes());
    }
    public Mage (String name) {
        this(name, 1);
    }
}
