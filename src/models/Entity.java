package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import enums.EnemyTier;
import events.combat.Died;
import interfaces.markers.CombatEvent;
import models.actions.Action;
import models.actions.core.BaseAttack;
import models.actions.core.Flee;
import models.stats.Affinities;
import models.stats.Attributes;
import utility.Dice;

public abstract class Entity {
    private String name;
    private int liv;
    private int hpMax;
    private int hp;
    private boolean alive;
    private Attributes attributes;
    private Affinities affinities;
    private Map <String, Action> actions;
    private EnemyTier tier;
    private int xpReward;

    private final double hpTalent;
    
    private static final double DEFAULT_STEP = 0.0;
    private static final int DEFAULT_STRENGTH = 0;
    private static final int DEFAULT_DEXTERITY = 0;
    private static final int DEFAULT_INTELLIGENCE = 0;
    private static final int DEFAULT_NATURE = 0;
    private static final int DEFAULT_SPIRIT = 0;
    private static final int DEFAULT_COSMOS = 0;
    private static final int BASE_HP_MAX = 10;
    private static final int DEFAULT_DAMAGE = 10;
    private static final double DEFAULT_EVASION = 0.0;
    private static final EnemyTier DEFAULT_TIER = EnemyTier.GREGARIOUS;
    private static final int LIV_CAP = 100;
    private static final double MAX_EVASION = 1.0;
    private static final double MIN_EVASION = 0.0;
    private static final int BASE_XP_REQ = 100;

    public static double rollHpTalent (double step) { //lo scaling del calcolo, ogni +1 = 0.10, 0.20 ecc.
        int tiro = Dice.roll(10);
        double modificatore = 0.0;

        if (tiro <= 4) modificatore -= (5-tiro)*step;
        if (tiro >  6) modificatore += (tiro-6)*step;
        return Math.max(0.1, 1 + modificatore); //non può mai scendere sotto 0.1, cioè il 10% degli hpMax
    }
    protected static int xpCurve(int liv) {
        if (liv <= 1) return 0;
        return (int) (BASE_XP_REQ * Math.pow(liv, 1.5));
    }
    
    public int getBaseDamage() {
        int baseDamage = getDefaultDamage()*(1 + (getAttributes().getBaseStrength()/5));
        return baseDamage;
    }
    public double getBaseEvasion() {
        double baseEvasion = getDefaultEvasion() + (getAttributes().getBaseDexterity()*0.05);
        if (baseEvasion >= MAX_EVASION)
            return MAX_EVASION;
        else if (baseEvasion <= MIN_EVASION)
            return MIN_EVASION;
        else
            return baseEvasion;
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
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean alive) {
        this.alive = alive;
    }
    public double getHpTalent() {
        return hpTalent;
    }
    public Attributes getAttributes() {
        return attributes;
    }
    public Affinities getAffinities() {
        return affinities;
    }
    public Map<String, Action> getActions () {
        return Collections.unmodifiableMap(actions);
    }
    public EnemyTier getTier() {
        return tier;
    }
    public void setTier(EnemyTier tier) {
        this.tier = tier;
        int xpCeil = xpCurve(this.liv + 1) - xpCurve(this.liv);
        this.xpReward = (int) ((xpCeil / 10.0) * tier.getMultiplier());
    }
    public int getXpReward() {
        return this.xpReward;
    }


    //Overridato per consentire ad ogni figlio di avere i propri parametri default
    public int getBaseHpMax() {
        return BASE_HP_MAX;
    }
    public int getDefaultDamage() {
        return DEFAULT_DAMAGE;
    }
    public double getDefaultEvasion() {
        return DEFAULT_EVASION;
    }
    public EnemyTier getDefaultTier() {
        return DEFAULT_TIER;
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


    //Constructor chain
    public Entity (String name, int liv, double step, Attributes attributes, Affinities affinities) {
        if (step > 0.0) hpTalent = rollHpTalent(step);
        else hpTalent = 1.0;
        this.name = name;
        setLiv(liv);
        this.hpMax = Math.max(1, (int) Math.round(hpCurve(this.liv)*hpTalent)); //min 1 hpMax, a prescindere dalle riduzioni
        this.hp = this.hpMax;
        this.attributes = new Attributes(attributes.getBaseStrength(), attributes.getBaseDexterity(), attributes.getBaseIntelligence());
        this.affinities = new Affinities(affinities.getBaseNature(), affinities.getBaseSpirit(), affinities.getBaseCosmos());                                                                              
        this.alive = true;
        this.actions = new LinkedHashMap<>();
        learnAction(new BaseAttack());
        learnAction(new Flee());
        setTier(getDefaultTier());
    }
    public Entity(String name, int liv, double step) {
        this(name,liv, step, 
            new Attributes(DEFAULT_STRENGTH, DEFAULT_DEXTERITY, DEFAULT_INTELLIGENCE),
            new Affinities(DEFAULT_NATURE, DEFAULT_SPIRIT, DEFAULT_COSMOS));
    }
    public Entity(String name, int liv) {
        this(name, liv, DEFAULT_STEP);
    }
    public Entity(String name) {
        this(name, 1);
    }
    
    public int hpCurve (int liv) {
        return (int) (getBaseHpMax() * Math.pow(liv, 1.5));
    }


    //metodi
    @Override
    public String toString() { // baby tier reflection, evito di dover fare override in ogni sottoclasse
        String classe = getClass().getSimpleName();
        return getName() + ", " + classe + ", liv: " + getLiv() + "\n   " + getHp() +"/" + getHpMax() + " HP";
    }

    public List<CombatEvent> takeDamage (int dmg) {
        List<CombatEvent> events = new ArrayList<>();
        if (!isAlive() || dmg <= 0) return events;
        if (getHp() <= dmg) {
            setAlive(false);
            setHp (0);
            events.add(new Died(this));
            return events;
        }
        setHp(getHp() - dmg);
        return events;
    }
    public boolean evade() {
        int success = 100 - (int) (getBaseEvasion()*100);
        int roll = Dice.roll(100);
        if ( roll > success) return true;
        else return false;
    }

    public List<Action> hasAvailableActions () {
        List<Action> actions = new ArrayList<>();
        for (Action a : getActions().values()) {
            if (a.getCdResidual() == 0 && a.getCtResidual() == -1) actions.add(a);
        }
        if (actions.isEmpty()) return null;
        return actions;
    }
    public boolean isReady () {
        return (getCurrent() == null && hasAvailableActions() != null);
    }
    public Map <String, Action> getAvailable() { //per ora solo cooldown esaurito
        Map <String, Action> m = new HashMap<>();
        for (Action a: getActions().values()) 
            if (a.getCdResidual() == 0) m.put(a.getClass().getSimpleName(), a);
        return m;
    }
    public Action getCurrent() {
        for (Action a: this.getActions().values()) if (a.getCtResidual() > 0) return a;
        return null;
    }
    public void learnAction (Action action) {
        String key = action.getClass().getSimpleName();
        if (actions.containsKey(key)) {
            System.out.println(this.getName()+" conosce già questa azione.");
            return;
        }
        action.initializeOwner(this);
        actions.put(key, action);
    }
    public Action getToBeResolved() {
        List<Action> actions = new ArrayList<>(getActions().values());
        for (Action a: actions) {
            if (a.getCtResidual() == 0) return a;
        }
        return null;
    }

    //temporaneo per scegliere sempre attacco base
    public Action autoChoose (Entity target) {
        if (getAvailable().isEmpty()) return null;
        Action a = getAvailable().get("BaseAttack");
        if (a == null) return null;
        a.setCdResidual(a.getCooldown());
        a.setCtResidual(a.getCastTime());
        //impostazione bersaglio, se single target un singolo bersaglio
        List<Entity> targets = new ArrayList<>();
        targets.add(target);
        a.setTarget(targets);
        return a; 
    }

    public void decreaseTimers (int time) {
        for (Action a: getActions().values()) {
            a.timePass(time);
        }
    }
}
