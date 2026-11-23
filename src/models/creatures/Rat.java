package models.creatures;

import models.Entity;

public class Rat extends Entity {

    private static final double STEP_RAT = 0.375; // un ratto può arrivare ad avere +- 150% di vita base
    private static final int RAT_DEFAULT_DAMAGE = 12;
    private static final double RAT_DEFAULT_EVASION = 0.10;
    private static final int RAT_BASE_HP = 40;

    public static double getStepRat() {
        return STEP_RAT;
    }
    public static int getRatDefaultDamage () {
        return RAT_DEFAULT_DAMAGE;
    }
    public static  double getRatDefaultEvasion () {
        return RAT_DEFAULT_EVASION;
    }
    @Override
    public int getBaseHpMax() { //il metodo CurveHp è dentro il costruttore di Entity
        return RAT_BASE_HP;
    }

    // Constructor chain
    public Rat(String name, int liv, double step, int baseDamage, double baseEvd) {
        super(name, liv, step, baseDamage, baseEvd);
    }
    public Rat(String name, int liv, double step) {
        this(name, liv, step, getRatDefaultDamage(), getRatDefaultEvasion());
    }
    public Rat(String name, double step) {
        this(name, 1, step);
    }
    public Rat(int liv, double step) {
        this("Ratto", liv, step, getRatDefaultDamage(), getRatDefaultEvasion());
    }
    public Rat(double step) {
        this("Ratto", 1, step);
    }

    public Rat(String name, int liv) {
        this(name, liv, getStepRat());
    }
    public Rat(String name) {
        this(name, 1, getStepRat());
    }
    public Rat(int liv) {
        this("Ratto", liv, getStepRat());
    }
    public Rat() {
        this("Ratto", 1, getStepRat());
    }
}
