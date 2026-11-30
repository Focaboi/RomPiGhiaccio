package models;

import combat.BattleUtils;
import models.stats.Affinities;
import models.stats.Attributes;
import utility.Dice;

public abstract class Entity {
    private String name;
    private int liv;
    private int hpMax;
    private int hp;
    private int baseDamage;
    private double baseEvasion;
    private boolean alive;
    private Attributes attributes;
    private Affinities affinities;

    private final double hpTalent;
    
    private static final int BASE_HP_MAX = 80;
    private static final int LIV_CAP = 100;
    private static final double MAX_EVASION = 1.0;
    private static final double MIN_EVASION = 0.0;
    private static final int DEFAULT_DAMAGE = 10;
    private static final double DEFAULT_EVASION = 0.0;

    public static double rollHpTalent (double step) { //lo scaling del calcolo, ogni +1 = 0.10, 0.20 ecc.
        int tiro = Dice.roll(10);
        double modificatore = 0.0;

        if (tiro <= 4) modificatore -= (5-tiro)*step;
        if (tiro >  6) modificatore += (tiro-6)*step;
        return Math.max(0.1, 1 + modificatore); //non può mai scendere sotto 0.1, cioè il 10% degli hpMax
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getLiv() {
        return liv;
    }
    public void setLiv(int liv) {
        if (liv >= LIV_CAP)
            this.liv = LIV_CAP;
        else if (liv <= 0)
            this.liv = 1;
        else
            this.liv = liv;
    }
    public int getHpMax() {
        return hpMax;
    }
    public void setHpMax(int hpMax) {
        this.hpMax = hpMax;
    }
    public int getHp() {
        return hp;
    }
    public void setHp(int hp) {
        if (hp >= hpMax) 
            this.hp = hpMax;
        else if (hp <= 0) {
            this.hp = 0;
            setAlive(false);
        } else this.hp = hp;
    }
    public int getBaseDamage() {
        return baseDamage;
    }
    public void setBaseDamage(int baseDamage) {
        this.baseDamage = baseDamage;
    }
    public double getBaseEvasion() {
        return baseEvasion;
    }
     public void setBaseEvasion(double evd) {
        if (evd >= MAX_EVASION)
            this.baseEvasion = MAX_EVASION;
        else if (evd <= MIN_EVASION)
            this.baseEvasion = MIN_EVASION;
        else
            this.baseEvasion = evd;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }
    public double getHpTalent() {
        return hpTalent;
    }

    public int getBaseHpMax() { //quello overridato dalle figlie con le proprie statistiche
        return BASE_HP_MAX;
    }

    public static int getLivCap() {
        return LIV_CAP;
    }
    public static double getMaxEvasion() {
        return MAX_EVASION;
    }
    public static double getMinEvasion() {
        return MIN_EVASION;
    }
    public static int getDefaultDamage() {
        return DEFAULT_DAMAGE;
    }
    public static double getDefaultEvasion() {
        return DEFAULT_EVASION;
    }


    //Constructor chain
    public Entity (String name, int liv, double step, int baseDamage, double baseEvasion, int strength, int dexterity, int intelligence, int nature, int spirit, int cosmos) {
        if (step > 0.0) hpTalent = rollHpTalent(step);
        else hpTalent = 1.0;
        this.name = name;
        setLiv(liv);
        this.hpMax = Math.max(1, (int) Math.round(hpCurve(this.liv)*hpTalent)); //min 1 hpMax, a prescindere dalle riduzioni
        this.hp = this.hpMax;
        this.baseDamage = baseDamage;
        setBaseEvasion(baseEvasion);                                                  
        this.alive = true;
        this.attributes = new Attributes(strength, dexterity, intelligence);
        this.affinities = new Affinities(nature, spirit, cosmos);                               
    }
    public Entity(String name, int liv, int baseDamage, double baseEvasion) {
        this(name,liv, 0.0, baseDamage, baseEvasion, 0, 0, 0, 0, 0, 0);
    }
    public Entity(String name, int liv, double step) {
        this(name, liv, step, DEFAULT_DAMAGE, DEFAULT_EVASION, 0, 0, 0, 0, 0, 0);
    }
    public Entity(String name, int liv, int strength, int dexterity, int intelligence) {
        this(name,liv, 0.0, DEFAULT_DAMAGE, DEFAULT_EVASION, strength, dexterity, intelligence, 0, 0, 0);
    }
    public Entity (String name, double step) {
        this(name, 1, step, DEFAULT_DAMAGE, DEFAULT_EVASION, 0, 0, 0, 0, 0, 0);
    }
    public Entity(String name, int liv) {
        this(name,liv, 0.0, DEFAULT_DAMAGE, DEFAULT_EVASION, 0, 0, 0, 0, 0, 0);
    }
    public Entity (String name) {
        this(name,1);
    }
    
    public int hpCurve (int liv) {
        return (int) (getBaseHpMax() * Math.pow(liv, 1.5));
    }

    public void takeDamage (int dmg) {
        if (!isAlive()) {
            System.out.println(getName()+" è morto.");
            return;
        }
        if (getHp() <= dmg) {
            setAlive(false);
            setHp (0);
            return;
        }
        setHp(getHp() - dmg);
    }

    public boolean evade() {
        int success = 100 - (int) (getBaseEvasion()*100);
        int roll = Dice.roll(100);
        if ( roll > success) return true;
        else return false;
    }

    public void baseAttack (Entity target) {
        if (target.evade()) {
            System.out.println("il bersaglio, "+target.getName()+" schiva l'attacco.");
            return;
        }
        else {
            BattleUtils.dealDamage(baseDamage, target);
            System.out.println(getName()+" colpisce il bersaglio per "+getBaseDamage()+" danni");
        } 
    }
}
