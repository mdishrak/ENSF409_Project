package edu.ucalgary.oop.exception;

/*throws when there is an error in the order system
* */
public class OrderException extends Exception {
    public OrderException(String message) {
        super(message);
    }
}