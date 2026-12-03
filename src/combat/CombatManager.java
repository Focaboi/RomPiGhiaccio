package combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import enums.CombatOutcome;
import interfaces.CombatEvent;
import models.Entity;
import models.adventurers.Hero;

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
    public List<Entity> getEnvironment() {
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

    public static void combat (Hero a, Entity b) {
        int t = 0;
        CombatOutcome result = null;
        while (a.isAlive() && b.isAlive()) {
            if (!a.isBusy()) a.choose();
            if (!b.isBusy()) b.choose();
            t = (a.getActions().residual() == Math.min(a.residual(), b.residual())) ? a : b;
            timePass(t);
            if (a.residual() == 0) act(a);
            if (b.residual() == 0) act(b);
        }
        if (result == CombatOutcome.VICTORY) {
            if (a.isAlive()) a.gainXp(b.getXp());
        }
        if (result == CombatOutcome.ENEMY_FLED) {
            System.out.println("La fuga alimenta il dubbio e sottrae la soddisfazione");
        }
        if (result == CombatOutcome.CASUALTY) {
            System.out.println("tutto è effimero, e può svanire da un momento all'altro...");
        }
    }
}
