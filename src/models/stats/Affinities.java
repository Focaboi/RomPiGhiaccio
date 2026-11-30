package models.stats;

public class Affinities {
    private int baseNature;
    private int baseSpirit;
    private int baseCosmos;
    
    private final int DEFAULT_NATURE = 0;
    private final int DEFAULT_SPIRIT = 0;
    private final int DEFAULT_COSMOS = 0;
    private static final int MAX_AFFINITY = 20;
    private static final int MIN_AFFINITY = -20;

    public int getDefaultNature() {
        return DEFAULT_NATURE;
    }
    public int getDefaultSpirit() {
        return DEFAULT_SPIRIT;
    }
    public int getDefaultCosmos() {
        return DEFAULT_COSMOS;
    }

    public int getBaseNature() {
        return baseNature;
    }
    public void setBaseNature(int baseNature) {
        if (baseNature >= MAX_AFFINITY)
            this.baseNature = MAX_AFFINITY;
        else if (baseNature <= MIN_AFFINITY)
            this.baseNature = MIN_AFFINITY;
        else
            this.baseNature = baseNature;
    }
    public int getNatureAffinity() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseNature;
    }

    public int getBaseSpirit() {
        return baseSpirit;
    }
    public void setBaseSpirit(int baseSpirit) {
        if (baseSpirit >= MAX_AFFINITY)
            this.baseSpirit = MAX_AFFINITY;
        else if (baseSpirit <= MIN_AFFINITY)
            this.baseSpirit = MIN_AFFINITY;
        else
            this.baseSpirit = baseSpirit;
    }
    public int getSpiritAffinity() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseSpirit;
    }

    public int getBaseCosmos() {
        return baseCosmos;
    }
    public void setBaseCosmos(int baseCosmos) {
        if (baseCosmos >= MAX_AFFINITY)
            this.baseCosmos = MAX_AFFINITY;
        else if (baseCosmos <= MIN_AFFINITY)
            this.baseCosmos = MIN_AFFINITY;
        else
            this.baseCosmos = baseCosmos;
    }
    public int getCosmosAffinity() { //quelli attuali, da modificare con equipaggiamento/buff etc.
        return baseCosmos;
    }

    public Affinities (int nature, int spirit, int cosmos) {
        setBaseNature(nature);
        setBaseSpirit(spirit);
        setBaseCosmos(cosmos);
    }
    public Affinities () {
        setBaseNature(getDefaultNature());
        setBaseSpirit(getDefaultSpirit());
        setBaseCosmos(getDefaultCosmos());
    }
}
