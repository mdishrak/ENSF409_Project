package edu.ucalgary.oop.model;
public class Filing extends FurnitureItem {
    private boolean rails;
    private boolean drawers;
    private boolean cabinet;

    public Filing(String id, String type, int price, String manuId, boolean rails, boolean drawers, boolean cabinet) {
        super(id, type, price, manuId);
        this.rails = rails;
        this.drawers = drawers;
        this.cabinet = cabinet;
    }

    @Override
    public boolean isUsable() {
        // For Filing, define what makes it usable.
        // Example: rails, drawers, and cabinet must be functional.
        return rails && drawers && cabinet;
    }

    // Getters for Filing-specific properties
    public boolean hasRails() {
        return rails;
    }

    public boolean hasDrawers() {
        return drawers;
    }

    public boolean hasCabinet() {
        return cabinet;
    }

    // ... Other methods specific to Filing ...
}
