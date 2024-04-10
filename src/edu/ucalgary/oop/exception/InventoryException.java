package edu.ucalgary.oop.exception;

// import java.sql.SQLException; not used
// inventory exception class that extends Exception class to handle exceptions in the inventory system when creating an order
// when there is not enough inventory to fulfill the order
//
public class InventoryException extends Exception {

    public InventoryException(String message) {
        // send a message saying that there is not enough inventory to fulfill the order.
        super(message);
    }
}