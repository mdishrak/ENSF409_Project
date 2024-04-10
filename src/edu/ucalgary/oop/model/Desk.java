package edu.ucalgary.oop.model;

public class Desk extends FurnitureItem {
    private boolean legs;
    private boolean top;
    private boolean drawer;

    public Desk(String id, String type, int price, String manuId, boolean legs, boolean top, boolean drawer) {
        super(id, type, price, manuId);
        this.legs = legs;
        this.top = top;
        this.drawer = drawer;
    }

    @Override
    public boolean isUsable() {
        // For Desk, define what makes it usable.
        // Example: legs, top, and drawer must all be present and functional.
        return legs && top && drawer;
    }

    // Getters for Desk-specific properties
    public boolean hasLegs() {
        return legs;
    }

    public boolean hasTop() {
        return top;
    }

    public boolean hasDrawer() {
        return drawer;
    }

    // ... Other methods specific to Desk ...
}

