package models.actions;

import models.Entity;
import models.stats.AffinityRequirement;
import models.stats.AttributeRequirement;

abstract public class Action {
    private int cooldown;
    private int cdResidual;
    private int castTime;
    private int ctResidual;
    private AttributeRequirement attributeReq;
    private AffinityRequirement affinityReq;
    private Entity owner = null;

    public static final int MIN_TIME_DELAY = 1;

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

    public int getCdResidual() {
        return cdResidual;
    }
    public void setCdResidual(int cdResidual) {
        this.cdResidual = cdResidual;
    }
    public int getCtResidual() {
        return ctResidual;
    }
    public void setCtResidual(int ctResidual) {
        this.ctResidual = ctResidual;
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
    public AffinityRequirement getAffinityReq() {
        return affinityReq;
    }
    public void setAffinityReq(AffinityRequirement affinityReq) {
        if (affinityReq == null) {
            this.affinityReq = null; //azioni che prescindono dall'affinità
        } else {
            this.affinityReq = new AffinityRequirement(
                affinityReq.getNature(),
                affinityReq.getSpirit(),
                affinityReq.getCosmos()
            );
        }
    }

    public Entity getOwner () {
        return this.owner;
    }
    private void setOwner (Entity owner) {
        this.owner = owner;
    }
    public void initializeOwner(Entity owner) throws IllegalStateException {
        if (this.owner == null && owner != null) setOwner(owner);
        else throw new IllegalStateException();
    }

    public Action(int cooldown, int castTime, AttributeRequirement attributeReq, AffinityRequirement affinityReq) {
        setCooldown(cooldown);
        setCastTime(castTime);
        setAttributeReq(attributeReq);
        setAffinityReq(affinityReq);
        setCdResidual(0);
    }
}
