package models.stats;

public class AttributeRequirement {
    private int strength;
    private int dexterity;
    private int intelligence;

    private static final int MAX_ATTRIBUTE_REQUIREMENT = 15;
    private static final int MIN_ATTRIBUTE_REQUIREMENT = 0;

    public int getStrength() {
        return strength;
    }
    public void setStrength(int strength) {
        if (strength >= MAX_ATTRIBUTE_REQUIREMENT)
            this.strength = MAX_ATTRIBUTE_REQUIREMENT;
        else if (strength <= MIN_ATTRIBUTE_REQUIREMENT)
            this.strength = MIN_ATTRIBUTE_REQUIREMENT;
        else
            this.strength = strength;
    }

    public int getDexterity() {
        return dexterity;
    }
    public void setDexterity(int dexterity) {
        if (dexterity >= MAX_ATTRIBUTE_REQUIREMENT)
            this.dexterity = MAX_ATTRIBUTE_REQUIREMENT;
        else if (dexterity <= MIN_ATTRIBUTE_REQUIREMENT)
            this.dexterity = MIN_ATTRIBUTE_REQUIREMENT;
        else
            this.dexterity = dexterity;
    }

    public int getIntelligence() {
        return intelligence;
    }
    public void setIntelligence(int intelligence) {
        if (intelligence >= MAX_ATTRIBUTE_REQUIREMENT)
            this.intelligence = MAX_ATTRIBUTE_REQUIREMENT;
        else if (intelligence <= MIN_ATTRIBUTE_REQUIREMENT)
            this.intelligence = MIN_ATTRIBUTE_REQUIREMENT;
        else
            this.intelligence = intelligence;
    }

    public AttributeRequirement(int strength, int dexterity, int intelligence) {
        setStrength(strength);
        setDexterity(dexterity);
        setIntelligence(intelligence);
    }

    public boolean isSatisfiedBy(Attributes attributes) {
        if (attributes == null) return false;
        return attributes.getStrength() >= this.strength &&
               attributes.getDexterity() >= this.dexterity &&
               attributes.getIntelligence() >= this.intelligence;
    }
}
