package models.stats;

public class Attributes {
    private int baseStr;
    private int baseDex;
    private int baseInt;
    
    private static final int MAX_BASE_ATTRIBUTE = 10;
    private static final int MIN_BASE_ATTRIBUTE = 0;

   

    public int getBaseStrength() {
        return baseStr;
    }
    public void setBaseStrength(int baseStr) {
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
   
    public int getBaseDexterity() {
        return baseDex;
    }
    public void setBaseDexterity(int baseDex) {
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
   
    public int getBaseIntelligence() {
        return baseInt;
    }
    public void setBaseIntelligence(int baseInt) {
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
        setBaseStrength(strength);
        setBaseDexterity(dexterity);
        setBaseIntelligence(intelligence);
    }
}
