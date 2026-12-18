package models.actions.core;

import java.util.ArrayList;
import java.util.List;

import enums.PossibleTarget;
import events.combat.Escaped;
import interfaces.markers.CombatEvent;
import models.Entity;
import models.actions.Action;
import utility.Dice;

public class Flee extends Action {
    
    private static final int DEFAULT_CD = MIN_TIME_DELAY;
    private static final int DEFAULT_CAST_TIME = 200;
    private static final PossibleTarget DEFAULT_FLEE_PT = PossibleTarget.ENEMIES;

    public static final int DEX_GAP_SUCCESS = 5; //per scappare sicuramente

    @Override
    public int getCastTime () {
        int t = DEFAULT_CAST_TIME;
        int dex = getOwner().getAttributes().getDexterity();
        return Math.max((int)(2.5*t -(0.2*t*dex)),MIN_TIME_DELAY);
    }
    @Override
    public PossibleTarget getDefaultPT() {
        return DEFAULT_FLEE_PT;
    }

    public Flee () {
        super(DEFAULT_CD, DEFAULT_CAST_TIME, null, null);
    }
    
    @Override 
    public List<CombatEvent> resolve () { //usa il getTarget() per risparmiare l'uso del parametro e utilizzare il campo List<Entity> già presente in Action
        int diff = 0, gap;
        for (Entity e : getTarget()) diff += e.getAttributes().getDexterity();
        gap = getOwner().getAttributes().getDexterity() - diff;
        int success = Math.max(1, Math.min(101, 51 + (gap * 10)));

        List<CombatEvent> events = new ArrayList<>();
        if (Dice.roll(100) >= success) {
            events.add(new Escaped(getOwner()));
            setCtResidual(CT_READY);
            return events;
        }
        setCtResidual(CT_READY);
        return events;
    }
}
