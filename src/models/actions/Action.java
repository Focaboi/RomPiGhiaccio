package models.actions;

import models.stats.Affinities;
import models.stats.AttributeRequirement;

abstract public class Action {
    private int cooldown;
    private int castTime;
    private AttributeRequirement attributeReq;
    private Affinities affinityReq;

    private static final int MIN_TIME_DELAY = 1;

    public int getCooldown() {
        return cooldown;
    }
    public void setCooldown(int cooldown) {
        if (cooldown < MIN_TIME_DELAY)
            this.cooldown = MIN_TIME_DELAY;
        else this.cooldown = cooldown;
    }
    public int getCastTime() {
        return castTime;
    }
    public void setCastTime(int castTime) {
        if (castTime < MIN_TIME_DELAY)
            this.castTime = MIN_TIME_DELAY;
        else this.castTime = castTime;
    }
    public AttributeRequirement getAttributeReq() {
        return attributeReq;
    }
    public void setAttributeReq(AttributeRequirement attributeReq) {
        if (attributeReq == null) {
            this.attributeReq = null; //azioni che prescindono dagli attributi
        } else {
            this.attributeReq = new AttributeRequirement(
                attributeReq.getStrength(),
                attributeReq.getDexterity(),
                attributeReq.getIntelligence()
            );
        }
    }
    public Affinities getAffinityReq() {
        return affinityReq;
    }
    public void setAffinityReq(Affinities affinityReq) {
        if (affinityReq == null) {
            this.affinityReq = null; //azioni che prescindono dall'affinità
        } else {
            this.affinityReq = new Affinities(
                affinityReq.getBaseNature(),
                affinityReq.getBaseSpirit(),
                affinityReq.getBaseCosmos()
            );
        }
    }

    public Action(int cooldown, int castTime, AttributeRequirement attributeReq, Affinities affinityReq) {
        setCooldown(cooldown);
        setCastTime(castTime);
        setAttributeReq(attributeReq);
        setAffinityReq(affinityReq);
    }
}
