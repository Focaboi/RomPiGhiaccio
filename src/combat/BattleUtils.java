package combat;

import models.Entity;
import models.adventurers.Hero;

public class BattleUtils {
    public static void dealDamage (int dmg, Entity target) {
        target.takeDamage(dmg);
    }

    public static void combat (Hero a, Entity b) {
        int t = 0;
        int result;
        while (a.isAlive() && b.isAlive()) {
            if (!a.isBusy()) a.act();
            if (!b.isBusy()) b.act();
            t = (a == Math.min(a.residual(), b.residual())) ? a : b;
            timePass(t);
            if (a.residual() == 0) execute(a);
            if (b.residual() == 0) execute(b);
        }
        if (result == 0) {
            if (a.isAlive()) a.gainXp(b.getXp());
        }
        if (result == 1) {
            System.out.println("La fuga alimenta il dubbio e sottrae la soddisfazione");
        }
        if (result == 2) {
            System.out.println("tutto è effimero, e può svanire da un momento all'altro...");
        }
    }
}
