package models.adventurers;

public class Warrior extends Hero{

    // Constructor chain
    public Warrior (String name, int liv, double step) {
        super(name, liv, step);
    }
    public Warrior (String name, double step) {
        this(name, 1, step);
    }
    public Warrior (String name, int liv) {
        this(name,liv, 0);
    }
    public Warrior (String name) {
        this(name,1, 0);
    }
}
