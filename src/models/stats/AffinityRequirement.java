package models.stats;

public class AffinityRequirement {
    private int nature;
    private int spirit;
    private int cosmos;    

    private static final int MAX_AFF_REQUIREMENT = 23;
    private static final int MIN_AFF_REQUIREMENT = -23;

    

    public int getNature() {
        return nature;
    }
    public void setNature(int nature) {
        if (nature >= MAX_AFF_REQUIREMENT)
            this.nature = MAX_AFF_REQUIREMENT;
        else if (nature <= MIN_AFF_REQUIREMENT)
            this.nature = MIN_AFF_REQUIREMENT;
        else
            this.nature = nature;
    }

    public int getSpirit() {
        return spirit;
    }
    public void setSpirit(int spirit) {
        if (spirit >= MAX_AFF_REQUIREMENT)
            this.spirit = MAX_AFF_REQUIREMENT;
        else if (spirit <= MIN_AFF_REQUIREMENT)
            this.spirit = MIN_AFF_REQUIREMENT;
        else
            this.spirit = spirit;
    }

    public int getCosmos() {
        return cosmos;
    }
    public void setCosmos(int cosmos) {
        if (cosmos >= MAX_AFF_REQUIREMENT)
            this.cosmos = MAX_AFF_REQUIREMENT;
        else if (cosmos <= MIN_AFF_REQUIREMENT)
            this.cosmos = MIN_AFF_REQUIREMENT;
        else
            this.cosmos = cosmos;
    }

    public AffinityRequirement(int nature, int spirit, int cosmos) {
        setNature(nature);
        setSpirit(spirit);
        setCosmos(cosmos);
    }

    private boolean karmicTest (int req, int affinity) { //clamp condizionale, se -Req -> < di, sennò > di
        if (req >= 0) return (affinity >= req);
        else          return (affinity <= req);
    }
    public boolean isSatisfiedBy(Affinities affinities) { //nei parametri le affinità di chi deve superare il check
        if (affinities == null) return false;
        return karmicTest(this.getNature(), affinities.getBaseNature()) &&
               karmicTest(this.getSpirit(), affinities.getBaseSpirit()) &&
               karmicTest(this.getCosmos(), affinities.getBaseCosmos());
    }
}
