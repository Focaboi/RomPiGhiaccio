package models.adventurers;

import models.stats.Affinities;
import models.stats.Attributes;

public class Monk extends Hero {

    private static final int DEFAULT_MONK_STRENGTH = 1;
    private static final int DEFAULT_MONK_DEXTERITY = 1;
    private static final int DEFAULT_MONK_INTELLIGENCE = 0;
    private static final int DEFAULT_MONK_NATURE = 1;
    private static final int DEFAULT_MONK_SPIRIT = 1;
    private static final int DEFAULT_MONK_COSMOS = 1;

    private static final int MONK_BASE_HP = 70;

    @Override
    public int getBaseHpMax() {
        return MONK_BASE_HP;
    }

    // Constructor chain
    public Monk (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super (name, liv, step, attributes, affinities);
    }
    public Monk (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_MONK_STRENGTH, DEFAULT_MONK_DEXTERITY, DEFAULT_MONK_INTELLIGENCE),
            new Affinities(DEFAULT_MONK_NATURE, DEFAULT_MONK_SPIRIT, DEFAULT_MONK_COSMOS));
    }
    public Monk (String name, int liv) {
        this(name, liv, getStepHeroes());
    }
    public Monk (String name) {
        this(name, 1);
    }
}
