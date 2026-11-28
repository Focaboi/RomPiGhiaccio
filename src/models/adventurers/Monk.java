package models.adventurers;

public class Monk extends Hero {
    
    // Constructor chain
    public Monk (String name, int liv, double step) {
        super(name, liv, step);
    }
    public Monk (String name, double step) {
        this(name, 1, step);
    }
    public Monk (String name, int liv) {
        this(name,liv, 0);
    }
    public Monk (String name) {
        this(name,1, 0);
    }
}
