package models.adventurers;

import models.stats.Affinities;
import models.stats.Attributes;

public class Warrior extends Hero{

    private static final int DEFAULT_WARRIOR_STRENGTH = 1;
    private static final int DEFAULT_WARRIOR_DEXTERITY = 1;
    private static final int DEFAULT_WARRIOR_INTELLIGENCE = 0;
    private static final int DEFAULT_WARRIOR_NATURE = 0;
    private static final int DEFAULT_WARRIOR_SPIRIT = -1;
    private static final int DEFAULT_WARRIOR_COSMOS = 2;

    private static final int WARRIOR_BASE_HP = 80;

    @Override
    public int getBaseHpMax() {
        return WARRIOR_BASE_HP;
    }

    // Constructor chain
    public Warrior (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super (name, liv, step, attributes, affinities);
    }
    public Warrior (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_WARRIOR_STRENGTH, DEFAULT_WARRIOR_DEXTERITY, DEFAULT_WARRIOR_INTELLIGENCE),
            new Affinities(DEFAULT_WARRIOR_NATURE, DEFAULT_WARRIOR_SPIRIT, DEFAULT_WARRIOR_COSMOS));
    }
    public Warrior (String name, int liv) {
        this(name, liv, getStepHeroes());
    }
    public Warrior (String name) {
        this(name, 1);
    }
}
