package models.creatures;

import models.Entity;

public class Rat extends Entity {

    private static final double STEP_RAT = 0.375; // un ratto può arrivare ad avere +150% di vita base
    private static final int RAT_BASE_DMG = 12;
    private static final double RAT_BASE_EVD = 0.10;
    private static final int RAT_BASE_HP = 40;

    public static double getSTEP_RAT() {
        return STEP_RAT;
    }
    public static int getRAT_BASE_DMG() {
        return RAT_BASE_DMG;
    }
    public static double getRAT_BASE_EVD() {
        return RAT_BASE_EVD;
    }
    @Override
    public int getBASE_HP_MAX() {
        return RAT_BASE_HP;
    }

    // Constructor chain
    public Rat(String name, int liv, double step, int baseDamage, double baseEvasion) {
        super(name, liv, step, baseDamage, baseEvasion);
    }
    public Rat(String name, int liv, double step) {
        this(name, liv, step, getRAT_BASE_DMG(), getRAT_BASE_EVD());
    }
    public Rat(String name, double step) {
        this(name, 1, step);
    }
    public Rat(int liv, double step) {
        this("Ratto", liv, step, getRAT_BASE_DMG(), getRAT_BASE_EVD());
    }
    public Rat(double step) {
        this("Ratto", 1, step);
    }

    public Rat(String name, int liv) {
        this(name, liv, getSTEP_RAT());
    }
    public Rat(String name) {
        this(name, 1, getSTEP_RAT());
    }
    public Rat(int liv) {
        this("Ratto", liv, getSTEP_RAT());
    }
    public Rat() {
        this("Ratto", 1, getSTEP_RAT());
    }
}
