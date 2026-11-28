package models.adventurers;

public class Druid extends Hero {

    // Constructor chain
    public Druid (String name, int liv, double step) {
        super(name, liv, step);
    }
    public Druid (String name, double step) {
        this(name, 1, step);
    }
    public Druid (String name, int liv) {
        this(name,liv, 0);
    }
    public Druid (String name) {
        this(name,1, 0);
    }
}
