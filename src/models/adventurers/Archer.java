package models.adventurers;

import models.stats.Affinities;
import models.stats.Attributes;

public class Archer extends Hero {

    private static final int DEFAULT_ARCHER_STRENGTH = 0;
    private static final int DEFAULT_ARCHER_DEXTERITY = 2;
    private static final int DEFAULT_ARCHER_INTELLIGENCE = 0;
    private static final int DEFAULT_ARCHER_NATURE = 2;
    private static final int DEFAULT_ARCHER_SPIRIT = -2;
    private static final int DEFAULT_ARCHER_COSMOS = 1;

    private static final int ARCHER_BASE_HP = 60;

    @Override
    public int getBaseHpMax() {
        return ARCHER_BASE_HP;
    }

    // Constructor chain
    public Archer (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super (name, liv, step, attributes, affinities);
    }
    public Archer (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_ARCHER_STRENGTH, DEFAULT_ARCHER_DEXTERITY, DEFAULT_ARCHER_INTELLIGENCE),
            new Affinities(DEFAULT_ARCHER_NATURE, DEFAULT_ARCHER_SPIRIT, DEFAULT_ARCHER_COSMOS));
    }
    public Archer (String name, int liv) {
        this(name, liv, getStepHeroes());
    }
    public Archer (String name) {
        this(name, 1);
    }
}
