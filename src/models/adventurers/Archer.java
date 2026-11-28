package models.adventurers;

public class Archer extends Hero {

    // Constructor chain
    public Archer (String name, int liv, double step) {
        super(name, liv, step);
    }
    public Archer (String name, double step) {
        this(name, 1, step);
    }
    public Archer(String name, int liv) {
        this(name,liv, 0);
    }
    public Archer (String name) {
        this(name,1, 0);
    }
}
