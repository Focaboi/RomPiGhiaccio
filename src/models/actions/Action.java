package models.actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import enums.PossibleTarget;
import interfaces.markers.CombatEvent;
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
    private List<Entity> target = null;

    private static final PossibleTarget DEFAULT_PT = PossibleTarget.ALL;

    public static final int MIN_TIME_DELAY = 1;
    public static final int CT_READY = -1; //valore sentinella: l'azione non è in casting, ne ha appena finito, dopo la risoluzione torna a -1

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
    public List<Entity> getTarget () {
        return Collections.unmodifiableList(target);
    }
    public Entity getSingleTarget (int position) {
        return getTarget().get(position);
    }
    public boolean addTarget (Entity entity) {
        if (entity == null) return false;
        return (target.add(entity));
    }
    public boolean setTarget (List<Entity> entities) {
        if (entities == null) return false;
        target.clear();
        return (target.addAll(entities));
    }
    public boolean setSingleTarget (Entity entity) {
        if (entity == null) return false;
        target.clear();
        return (target.add(entity));
    }
    public PossibleTarget getDefaultPT() {
        return DEFAULT_PT;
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
        setCtResidual(CT_READY); 
        target = new ArrayList<>();
    }

    //metodi
    @Override
    public String toString() {
        return getClass().getSimpleName() + " - CoolDown: " + cooldown + ", Residual: " + cdResidual + "\n      Cast Time: " + castTime + ", Residual: "
                + ctResidual + "\n      AttributeReq: " + attributeReq + ", AffinityReq: " + affinityReq;
    }

    public void timePass (int time) {
        if (time < 0) throw new IllegalArgumentException();

        if (cdResidual > 0) cdResidual = Math.max(0, cdResidual - time);
        if (ctResidual > 0) ctResidual = Math.max(0, ctResidual - time);
    }

    public abstract List<CombatEvent> resolve();
}
