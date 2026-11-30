package models.stats;

public class Attributes {
    private int baseStr;
    private int baseDex;
    private int baseInt;
    
    private final int DEFAULT_STRENGTH = 0;
    private final int DEFAULT_DEXTERITY = 0;
    private final int DEFAULT_INTELLIGENCE = 0;
    private static final int MAX_BASE_ATTRIBUTE = 10;
    private static final int MIN_BASE_ATTRIBUTE = 0;

    public int getDefaultStrength() {
        return DEFAULT_STRENGTH;
    }
    public int getDefaultDexterity() {
        return DEFAULT_DEXTERITY;
    }
    public int getDefaultIntelligence() {
        return DEFAULT_INTELLIGENCE;
    }

    public int getBaseStr() {
        return baseStr;
    }
    public void setBaseStr(int baseStr) {
        if (baseStr >= MAX_BASE_ATTRIBUTE)
            this.baseStr = MAX_BASE_ATTRIBUTE;
        else if (baseStr <= MIN_BASE_ATTRIBUTE)
            this.baseStr = MIN_BASE_ATTRIBUTE;
        else
            this.baseStr = baseStr;
    }
    public int getStrength() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseStr;
    }
   
    public int getBaseDex() {
        return baseDex;
    }
    public void setBaseDex(int baseDex) {
         if (baseDex >= MAX_BASE_ATTRIBUTE)
            this.baseDex = MAX_BASE_ATTRIBUTE;
        else if (baseDex <= MIN_BASE_ATTRIBUTE)
            this.baseDex = MIN_BASE_ATTRIBUTE;
        else
            this.baseDex = baseDex;
    }
    public int getDexterity() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseDex;
    }
   
    public int getBaseInt() {
        return baseInt;
    }
    public void setBaseInt(int baseInt) {
         if (baseInt >= MAX_BASE_ATTRIBUTE)
            this.baseInt = MAX_BASE_ATTRIBUTE;
        else if (baseInt <= MIN_BASE_ATTRIBUTE)
            this.baseInt = MIN_BASE_ATTRIBUTE;
        else
            this.baseInt = baseInt;
    }
    public int getIntelligence() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseInt;
    }

    public Attributes (int strength, int dexterity, int intelligence) {
        setBaseStr(strength);
        setBaseDex(dexterity);
        setBaseInt(intelligence);
    }
    public Attributes () {
        setBaseStr(getDefaultStrength());
        setBaseDex(getDefaultDexterity());
        setBaseInt(getDefaultIntelligence());
    }
}
