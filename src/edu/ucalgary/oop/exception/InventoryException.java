package edu.ucalgary.oop.exception;

import java.sql.SQLException;

public class InventoryException extends Exception {
    public InventoryException(String message) {
        super(message);
    }
}