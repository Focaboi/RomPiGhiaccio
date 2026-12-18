package models.actions.core;

import java.util.ArrayList;
import java.util.List;

import combat.BattleUtils;
import enums.PossibleTarget;
import events.combat.DamageDealt;
import events.combat.DamageEvaded;
import interfaces.markers.CombatEvent;
import models.actions.Action;

public class BaseAttack extends Action {

    private static final int DEFAULT_CD = 20;
    private static final int DEFAULT_CAST_TIME = 50;
    private static final PossibleTarget DEFAULT_BASEATTACK_PT = PossibleTarget.ALL;

    @Override
    public int getCastTime () {
        int t = DEFAULT_CAST_TIME;
        int dex = getOwner().getAttributes().getDexterity();
        return Math.max((int)(2*t -(0.2*t*dex)),MIN_TIME_DELAY);
    }
    @Override
    public int getCooldown () {
        int t = DEFAULT_CD;
        int intel = getOwner().getAttributes().getIntelligence();
        return Math.max((int)(2*t -(0.2*t*intel)),MIN_TIME_DELAY);
    }
    @Override
    public PossibleTarget getDefaultPT() {
        return DEFAULT_BASEATTACK_PT;
    }

    public BaseAttack () {
        super( DEFAULT_CD, DEFAULT_CAST_TIME, null, null);
    }
    
    @Override
    public List<CombatEvent> resolve () {
        if (getTarget().isEmpty()) throw new IllegalArgumentException();

        List <CombatEvent> events = new ArrayList<>();
        setCtResidual(CT_READY);
        if (getTarget().get(0).evade()) {
            events.add(new DamageEvaded(getSingleTarget(0), getOwner().getBaseDamage()));
            return events;
        }
        else {
            BattleUtils.dealDamage(getOwner().getBaseDamage(), getTarget().get(0));
            events.add(new DamageDealt(getOwner(), getSingleTarget(0), getOwner().getBaseDamage()));
            return events;
        }
    }
}
