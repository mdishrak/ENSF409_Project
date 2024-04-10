package edu.ucalgary.oop.model;

// recieves the id, type, price, and manuId from the FurnitureItem class and creates chair object with the given parameters

public class Chair extends FurnitureItem {
    private final boolean legs;
    private final boolean arms;
    private final boolean seat;
    private final boolean cushion;

    public Chair(String id,
                 String type,
                 int price,
                 String manuId,
                 boolean legs,
                 boolean arms,
                 boolean seat,
                 boolean cushion
    ) {
        super(id, type, price, manuId);
        this.legs = legs;
        this.arms = arms;
        this.seat = seat;
        this.cushion = cushion;
    }

    @Override
    public boolean isUsable() {
        // For Chair, all parts must be in usable condition to be considered usable.
        // if the bool value is N, then the part is not usable.
        // verify using dbBooleanValue interface

        return legs && arms && seat && cushion;
    }

}
