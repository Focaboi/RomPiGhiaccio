package combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import enums.CombatOutcome;
import events.combat.CombatEnded;
import events.combat.CombatStarted;
import events.combat.DamageDealt;
import events.combat.Escaped;
import interfaces.markers.CombatEvent;
import models.Entity;
import models.actions.Action;

public class CombatManager {

    private int time;
    private List<Entity> playerSide;
    private List<Entity> environmentSide;
    private List<CombatEvent> events;

    public int getTime() {
        return time;
    }

    public List<Entity> getPlayerSide() {
        return Collections.unmodifiableList(playerSide);
    }

    public List<Entity> getEnvironmentSide() {
        return Collections.unmodifiableList(environmentSide);
    }

    public List<CombatEvent> getEvents() {
        return Collections.unmodifiableList(events);
    }

    public CombatManager() {
        this.time = 0;
        this.playerSide = new ArrayList<>();
        this.environmentSide = new ArrayList<>();
        this.events = new ArrayList<>();
    }

    // metodi
    public List<Entity> sameTeam(Entity e) {
        if ((playerSide).contains(e))
            return getPlayerSide();
        if ((environmentSide).contains(e))
            return getEnvironmentSide();
        else
            throw new IllegalArgumentException();
    }

    public List<Entity> opposingTeam(Entity e) {
        if ((playerSide).contains(e))
            return getEnvironmentSide();
        else if ((environmentSide).contains(e))
            return getPlayerSide();
        else
            throw new IllegalArgumentException();
    }

    public void timePass(int passed) {
        time += passed;
    }

    private List<Entity> ready(List<Entity> side) {
        List<Entity> ready = new ArrayList<>();
        for (Entity e : side) {
            if (e.isReady())
                ready.add(e);
        }
        return ready;
    }

    private List<Entity> survivors(List<Entity> side) {
        List<Entity> survivors = new ArrayList<>();
        for (Entity e : side) {
            if (e.isAlive())
                survivors.add(e);
        }
        if (!survivors.isEmpty())
            return survivors;
        return null;
    }

    private int minCastTime(List<Entity> a, List<Entity> b) {
        List<Entity> all = new ArrayList<>(a);
        all.addAll(b);
        int min = 10000;
        for (Entity e : all) {
            Action current = e.getCurrent();
            if (current != null && current.getCtResidual() < min)
                min = current.getCtResidual();
        }
        return min;
    }

    private List<Action> getToBeResolvedList(List<Entity> all) {
        List<Action> actions = new ArrayList<>();
        for (Entity e : all) {
            Action a = e.getToBeResolved();
            if (a != null)
                actions.add(a);
        }
        return actions;
    }

    
    public void combat (List<Entity> party, List<Entity> environment) {
        events.add(new CombatStarted());
        Entity player = party.get(0);
        
        //condizioni affinchè sia considerabile un combattimento in corso
        while (player.isAlive() && survivors(environment) != null) { 
            playerSide.clear();
            playerSide = survivors(party);
            environmentSide.clear();
            environmentSide = survivors(environment);
            
            List<Entity> all = new ArrayList<>(playerSide);
            all.addAll(environmentSide);
            
            //pianificazione
            while (!ready(playerSide).isEmpty() || !ready(environmentSide).isEmpty()) { 
                List<Entity> toBePrompted = new ArrayList<>(ready(playerSide));
                toBePrompted.addAll(ready(environmentSide));
                while (!toBePrompted.isEmpty()) {
                    Entity playing = toBePrompted.get(0);
                    playing.chooseAction(opposingTeam(playing).get(0));
                    toBePrompted.remove(0);
                }
            }
            int t = minCastTime(playerSide, environmentSide);
            for (Entity e: all) e.decreaseTimers(t);
            List<Action> toBeResolved = new ArrayList<>(getToBeResolvedList(all));

            //risoluzione
            for(Action a: toBeResolved) {
                events.addAll(a.resolve());
                if (hasEscaped(a.getOwner())) sameTeam(a.getOwner()).remove(a.getOwner()); //rimuove fuggiaschi dallo scontro
            }
        }
        //esito
        if (!player.isAlive()) {
            events.add(new CombatEnded(CombatOutcome.DEFEAT));
        } else if (hasEscaped(player)) {
            events.add(new CombatEnded(CombatOutcome.PLAYER_FLED));
        } else if (enemiesEscaped(player) > 0) {
            events.add(new CombatEnded(CombatOutcome.ENEMY_FLED));
        } else if (HasBeenDamaged(player)) {
            events.add(new CombatEnded(CombatOutcome.VICTORY));
        } else {
            events.add(new CombatEnded(CombatOutcome.FLAWLESS_VICTORY));
        }
    }

    //metodi per cercare negli eventi
    public boolean HasBeenDamaged(Entity player) {
        for (CombatEvent event : events) {
            if (event instanceof DamageDealt damaged && damaged.target().equals(player))
                return true;
        }
        return false;
    }
    public boolean hasEscaped(Entity player) {
        for (CombatEvent event : events) {
            if (event instanceof Escaped escaped && escaped.entity().equals(player))
                return true;
        }
        return false;
    }
    public int enemiesEscaped (Entity player) {
        int c = 0;
        for (CombatEvent event : events) {
            if (event instanceof Escaped escaped && escaped.entity() != (player))
            c += 1;
        }
        return c;
    }
    public boolean HasWon(Entity entity) {
        for (CombatEvent event : events) {
            if (event instanceof CombatEnded combatEnded && 
                (combatEnded.outcome().equals(CombatOutcome.VICTORY) || 
                (combatEnded.outcome().equals(CombatOutcome.FLAWLESS_VICTORY))))
                return true;
        }
        return false;
    }
}
