package combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import controller.PlayerController;
import enums.CombatOutcome;
import enums.PossibleTarget;
import events.combat.CombatEnded;
import events.combat.CombatStarted;
import events.combat.DamageDealt;
import events.combat.Escaped;
import interfaces.markers.CombatEvent;
import models.Entity;
import models.actions.Action;
import models.adventurers.Hero;

public class CombatManager {

    private int time;
    private List<Entity> playerSide;
    private List<Entity> environmentSide;
    private List<CombatEvent> events;

    //Dipendenza
    private PlayerController playerController; 

    private final static int SENTINEL_TIME = 10000;

    public int getTime() {
        return time;
    }

    public List<Entity> getPlayerSide() {
        return Collections.unmodifiableList(playerSide);
    }

    public List<Entity> getEnvironmentSide() {
        return Collections.unmodifiableList(environmentSide);
    }

    public List<Entity> getAll() {
        List<Entity> all = new ArrayList<>(playerSide);
        all.addAll(environmentSide);
        return all;
    }

    public List<CombatEvent> getEvents() {
        return Collections.unmodifiableList(events);
    }

    public CombatManager() {
        this.time = 0;
        this.playerSide = new ArrayList<>();
        this.environmentSide = new ArrayList<>();
        this.events = new ArrayList<>();
        this.playerController = new PlayerController();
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
            if (e.isAlive() && !hasEscaped(e))
                survivors.add(e);
        }
        return survivors;
    }

    private int minCastTime(List<Entity> a, List<Entity> b) {
        List<Entity> all = new ArrayList<>(a);
        all.addAll(b);
        int min = SENTINEL_TIME;
        for (Entity e : all) {
            Action current = e.getCurrent();
            if (current != null && current.getCtResidual() < min)
                min = current.getCtResidual();
            System.out.println(e + " | current: " + e.getCurrent()
            + " | available: " + e.getAvailable().size());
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

    public void combat(List<Entity> party, List<Entity> environment) {
        if (party == null || party.isEmpty() || environment == null || environment.isEmpty())
            throw new IllegalArgumentException("Liste di entità non popolate o inizializzate");
        events.add(new CombatStarted());
        Entity player = party.get(0);
        playerSide.addAll(party);
        environmentSide.addAll(environment);
        List<Entity> all = new ArrayList<>(playerSide);
        all.addAll(environmentSide);
        int totalRewardXp = 0;

        // condizioni affinchè sia considerabile un combattimento in corso
        while (player.isAlive() && playerSide.contains(player) && !environmentSide.isEmpty()) {
            // pianificazione
            while (!playerSide.isEmpty() && (!ready(playerSide).isEmpty() || !ready(environmentSide).isEmpty())) {
                List<Entity> toBePrompted = new ArrayList<>(ready(playerSide));
                toBePrompted.addAll(ready(environmentSide));
                while (!toBePrompted.isEmpty()) {
                    Entity playing = toBePrompted.get(0);
                    if (playerSide.contains(playing)) {
                        System.out.println(playing.getName() + ", è il tuo turno");
                        Action choice = playerController.chooseAction(playing);
                        if (choice == null) {
                            toBePrompted.remove(0); //skippa la scelta per questo turno e procede
                            continue;
                        }
                        PossibleTarget pool = choice.getDefaultPT();
                        if (pool == PossibleTarget.ALL) playerController.chooseTarget(choice, getAll());
                        else if (pool == PossibleTarget.ENEMIES) playerController.chooseTarget(choice, opposingTeam(playing));
                        else if (pool == PossibleTarget.ALLIES) playerController.chooseTarget(choice, sameTeam(playing));
                        else if (pool == PossibleTarget.SELF) choice.setSingleTarget(playing);
                    }
                    else playing.autoChoose(opposingTeam(playing).get(0)); // sceglie il target, da incorporare ad un AI o ad una classe
                    toBePrompted.remove(0);
                }
                if (toBePrompted.isEmpty()) break;
            }
            int min = minCastTime(playerSide, environmentSide);
            int t = (min != SENTINEL_TIME) ? min : 0;
            for (Entity e : all)
                e.decreaseTimers(t);
            List<Action> toBeResolved = new ArrayList<>(getToBeResolvedList(all));

            // risoluzione
            for (Action a : toBeResolved) {
                events.addAll(a.resolve());
            }
            // scrematura morti/fughe
            playerSide.retainAll(survivors(playerSide));
            for (Entity e: environmentSide) {
                if (!e.isAlive()) totalRewardXp += e.getXpReward();
                else if (hasEscaped(e)) totalRewardXp += ((int) e.getXpReward()*0.2);
            }
            environmentSide.retainAll(survivors(environmentSide));
            all.clear();
            all.addAll(playerSide); all.addAll(environmentSide);
        }
        playerSide.clear();
        environmentSide.clear();
        Hero heroPlayer = (Hero) player;
        
        // esito
        if (!player.isAlive()) {
            events.add(new CombatEnded(CombatOutcome.DEFEAT));
        } else if (hasEscaped(player)) {
            events.add(new CombatEnded(CombatOutcome.PLAYER_FLED));
            heroPlayer.gainXp((int) (totalRewardXp * 0.1));
        } else if (enemiesEscaped(environment) > 0) {
            events.add(new CombatEnded(CombatOutcome.ENEMY_FLED));
            heroPlayer.gainXp(totalRewardXp);
        } else if (HasBeenDamaged(player)) {
            events.add(new CombatEnded(CombatOutcome.VICTORY));
            heroPlayer.gainXp(totalRewardXp);
        } else {
            events.add(new CombatEnded(CombatOutcome.FLAWLESS_VICTORY));
            heroPlayer.gainXp((int) (totalRewardXp * 1.2));
        }
    }

    // metodi per cercare negli eventi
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

    public int enemiesEscaped(List <Entity> enemies) {
        int c = 0;
        for (CombatEvent event : events) {
            if (event instanceof Escaped escaped && enemies.contains(escaped.entity()))
                c += 1;
        }
        return c;
    }

    public boolean HasWon() {
        for (CombatEvent event : events) {
            if (event instanceof CombatEnded combatEnded &&
                    (combatEnded.outcome().equals(CombatOutcome.VICTORY) ||
                            (combatEnded.outcome().equals(CombatOutcome.FLAWLESS_VICTORY))))
                return true;
        }
        return false;
    }
}