package edu.ucalgary.oop.controller;

import edu.ucalgary.oop.GUI.MainGui;
import edu.ucalgary.oop.exception.InventoryException;
import edu.ucalgary.oop.service.InventoryService;
import edu.ucalgary.oop.service.OrderService;

import java.util.Scanner;

/* this class is responsible for interacting with the user
the first prompt asks the user to enter the furniture category any of the following: chair, table, lamp or filing
the second prompt asks the user to enter the furniture type any of the following: mesh, task, small, swing arm, etc.
the third prompt asks the user to enter the number of items
the user input is then passed to the orderService to create an order
the order confirmation is then printed to the console and the user is asked if they would like to place another order


if yes
the user is prompted to enter the furniture category, type and number of items again

if no
the interaction ends and output.txt is generated with the order confirmation with the help of the fileGenerator.java

* */

public class ConsoleController {
    private final InventoryService inventoryService;
    private final OrderService orderService;
    private final Scanner scanner;
    private final MainGui gui;

    private String category;
    private String type;
    private int numItems;
    private int step = 0;

    public ConsoleController(InventoryService inventoryService, OrderService orderService, MainGui gui){
        this.inventoryService = inventoryService;
        this.orderService = orderService;
        this.scanner = new Scanner(System.in);
        this.gui = gui;
        gui.setSubmitAction(this::handleInput);
    }

    public void startInteraction() {
        boolean continueInteraction = true;
//        while (continueInteraction) {
//            System.out.println("Welcome to the Furniture Ordering System");
//            System.out.println("Please enter the furniture category (e.g. chair, desk, lamp or filing): ");

            ///////// GUI establishment in progress


            gui.appendOutput("Welcome to the Furniture Ordering System");
            gui.appendOutput("Please enter the furniture category (e.g. chair, desk, lamp or filing): ");

//            String category = scanner.nextLine().toLowerCase();
//
////            System.out.println("Please enter the furniture type (e.g. mesh, standing, small, swing arm, etc.): ");
//            gui.appendOutput("Please enter the furniture type (e.g. mesh, standing, small, swing arm, etc.): ");
//            String type = scanner.nextLine().toLowerCase();
//
////            System.out.println("Please enter the number of items (int value > 0): ");
//            gui.appendOutput("Please enter the number of items (int value > 0): ");
//            int numItems = Integer.parseInt(scanner.nextLine());
//
//            // Call to service layer to handle the business logic
//            String orderConfirmation = null;
//            try {
//                orderConfirmation = orderService.createOrder(category, type, numItems);
//            } catch (InventoryException e) {
////                System.out.println("An error occurred while processing the order: " + e.getMessage());
//                gui.appendOutput("An error occurred while processing the order: " + e.getMessage());
//                e.printStackTrace();
//            }
////            System.out.println(orderConfirmation);
//            gui.appendOutput(orderConfirmation);
//
//            // Check if the user wants to continue or exit
////            System.out.println("Would you like to place another order? (yes/no)");
//            gui.appendOutput("Would you like to place another order? (yes/no)");
//            String userChoice = scanner.nextLine();
//            if ("no".equalsIgnoreCase(userChoice)) {
//                continueInteraction = false;
//            }
////        }
    }

    ///////////////
    private void handleInput() {
        String input = gui.getInput();
        gui.clearInput();

        // Process the input and update the GUI
        // ... other code ...

        switch (step) {
            case 0:
                category = input.toLowerCase();
                gui.appendOutput("Please enter the furniture type (e.g. mesh, standing, small, swing arm, etc.): ");
                break;
            case 1:
                type = input.toLowerCase();
                gui.appendOutput("Please enter the number of items (int value > 0): ");
                break;
            case 2:
                numItems = Integer.parseInt(input);
                String orderConfirmation = null;
                try {
                    orderConfirmation = orderService.createOrder(category, type, numItems);
                } catch (InventoryException e) {
                    gui.appendOutput("An error occurred while processing the order: " + e.getMessage());
                    e.printStackTrace();
                }
                gui.appendOutput(orderConfirmation);
                gui.appendOutput("Would you like to place another order? (yes/no)");
                break;
            case 3:
                if ("no".equalsIgnoreCase(input)) {
                    return;
                } else {
                    gui.appendOutput("Please enter the furniture category (e.g. chair, desk, lamp or filing): ");
                }
                break;
        }
        step = (step + 1) % 4;
    }


}
