package edu.ucalgary.oop.model;

public class Lamp extends FurnitureItem {
    private boolean base;
    private boolean bulb;

    public Lamp(String id, String type, int price, String manuId, boolean base, boolean bulb) {
        super(id, type, price, manuId);
        this.base = base;
        this.bulb = bulb;
    }

    @Override
    public boolean isUsable() {
        // For Lamp, define what makes it usable.
        // Example: both base and bulb must be functional.
        return base && bulb;
    }

    // Getters for Lamp-specific properties
    public boolean hasBase() {
        return base;
    }

    public boolean hasBulb() {
        return bulb;
    }

    // ... Other methods specific to Lamp ...
}
