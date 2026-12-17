package models.creatures;

import enums.EnemyTier;
import models.Entity;
import models.stats.Affinities;
import models.stats.Attributes;

public class Rat extends Entity {

    private static final int DEFAULT_RAT_STRENGTH = 0;
    private static final int DEFAULT_RAT_DEXTERITY = 2;
    private static final int DEFAULT_RAT_INTELLIGENCE = 0;
    private static final int DEFAULT_RAT_NATURE = 2;
    private static final int DEFAULT_RAT_SPIRIT = -1;
    private static final int DEFAULT_RAT_COSMOS = 0;
    private static final EnemyTier DEFAULT_RAT_TIER = EnemyTier.PREY;

    private static final double STEP_RAT = 0.375; // un ratto può arrivare ad avere +- 150% di vita base
    private static final int RAT_DEFAULT_DAMAGE = 12;
    private static final double RAT_DEFAULT_EVASION = 0.10;
    private static final int RAT_BASE_HP = 40;

    public static double getStepRat() {
        return STEP_RAT;
    }

    @Override
    public int getDefaultDamage () {
        return RAT_DEFAULT_DAMAGE;
    }
    @Override
    public double getDefaultEvasion () {
        return RAT_DEFAULT_EVASION;
    }
    @Override
    public int getBaseHpMax() { //il metodo CurveHp è dentro il costruttore di Entity
        return RAT_BASE_HP;
    }
    @Override
    public EnemyTier getDefaultTier() {
        return DEFAULT_RAT_TIER;
    }

    // Constructor chain
    public Rat (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        super(name, liv, step, attributes, affinities);
    }
    public Rat (String name, int liv, double step) {
        this(name, liv, step,
            new Attributes(DEFAULT_RAT_STRENGTH, DEFAULT_RAT_DEXTERITY, DEFAULT_RAT_INTELLIGENCE),
            new Affinities(DEFAULT_RAT_NATURE, DEFAULT_RAT_SPIRIT, DEFAULT_RAT_COSMOS));
    }
    public Rat (String name, int liv) {
        this(name, liv, getStepRat());
    }
    public Rat (String name) {
        this(name, 1);
    }
}
