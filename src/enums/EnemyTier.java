package enums;

public enum EnemyTier {
    PREY(0.25),             //easy    foe
    GREGARIOUS(0.50),       //regular foe
    PREDATOR(1.00),         //strong  foe
    AWARE(2.50),            //miniboss
    SENTIENT(10.00);        //boss, ultra hard foe

    private final double multiplier;

    EnemyTier(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
