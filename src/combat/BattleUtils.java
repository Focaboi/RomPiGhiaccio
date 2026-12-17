package combat;

import models.Entity;

public class BattleUtils {
    public static void dealDamage (int dmg, Entity target) {
        target.takeDamage(dmg);
    }
    public static void attack (int dmg, Entity target) {
        if (!target.evade()) target.takeDamage(dmg);
    }
}
