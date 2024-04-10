package edu.ucalgary.oop.model;

/*is an abstract method that instantiates
* */

public abstract class FurnitureItem {
    protected String id;
    protected String type;
    protected int price;
    protected String manuId;

    public FurnitureItem(String id, String type, int price, String manuId) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.manuId = manuId;
    }

    // Abstract method that must be implemented by subclasses to check if the item is usable
    public abstract boolean isUsable();

    // Common methods that all furniture items might have
    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public int getPrice() {
        return price;
    }

    public String getManuId() {
        return manuId;
    }


}
