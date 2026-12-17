package enums;

public enum EnemyTier {
    PREY(0.25),   //easy encounter
    GREGARIOUS(0.50),  //regular encounter
    PREDATOR(1.00),    //strong enemy/enemies
    AWARE(2.50),    //miniboss
    SENTIENT(10.00);    //boss, ultra hard encounters

    private final double multiplier;

    EnemyTier(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
