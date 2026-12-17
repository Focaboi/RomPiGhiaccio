package models.adventurers;

import models.stats.Affinities;
import models.stats.Attributes;

public class Druid extends Hero {

    private static final int DEFAULT_DRUID_STRENGTH = 0;
    private static final int DEFAULT_DRUID_DEXTERITY = 0;
    private static final int DEFAULT_DRUID_INTELLIGENCE = 1;
    private static final int DEFAULT_DRUID_NATURE = 3;
    private static final int DEFAULT_DRUID_SPIRIT = 3;
    private static final int DEFAULT_DRUID_COSMOS = -2;

    private static final int DRUID_BASE_HP = 60;

    @Override
    public int getBaseHpMax() {
        return DRUID_BASE_HP;
    }

    // Constructor chain
    public Druid (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super (name, liv, step, attributes, affinities);
    }
    public Druid (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_DRUID_STRENGTH, DEFAULT_DRUID_DEXTERITY, DEFAULT_DRUID_INTELLIGENCE),
            new Affinities(DEFAULT_DRUID_NATURE, DEFAULT_DRUID_SPIRIT, DEFAULT_DRUID_COSMOS));
    }
    public Druid (String name, int liv) {
        this(name, liv, getStepHeroes());
    }
    public Druid (String name) {
        this(name, 1);
    }
}
