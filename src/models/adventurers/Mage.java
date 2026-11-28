package models.adventurers;

public class Mage extends Hero {
    
    // Constructor chain
    public Mage (String name, int liv, double step) {
        super(name, liv, step);
    }
    public Mage (String name, double step) {
        this(name, 1, step);
    }
    public Mage (String name, int liv) {
        this(name,liv, 0);
    }
    public Mage (String name) {
        this(name,1, 0);
    }
}
