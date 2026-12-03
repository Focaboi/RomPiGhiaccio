package models.actions.core;

import combat.BattleUtils;
import models.Entity;
import models.actions.Action;
import models.stats.AffinityRequirement;
import models.stats.AttributeRequirement;

public class BaseAttack extends Action {

    private static final int DEFAULT_CD = 20;
    private static final int DEFAULT_CAST_TIME = 50;
    private static final AttributeRequirement DEFAULT_ATT_REQ = new AttributeRequirement(0,0,0);
    private static final AffinityRequirement DEFAULT_AFF_REQ = new AffinityRequirement(0, 0, 0);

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

    public BaseAttack () {
        super( DEFAULT_CD, DEFAULT_CAST_TIME, DEFAULT_ATT_REQ, DEFAULT_AFF_REQ);
    }

    public void act (Entity target) {
        if (target == null) throw new IllegalArgumentException();
        if (target.evade()) {
            System.out.println(target.getName()+" schiva l'attacco.");
            return;
        }
        else {
            BattleUtils.dealDamage(getOwner().getBaseDamage(), target);
            System.out.println(getOwner().getName()+" colpisce il bersaglio per "+getOwner().getBaseDamage()+" danni");
        } 
    }
}
