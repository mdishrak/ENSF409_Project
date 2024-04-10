package edu.ucalgary.oop.controller;

import edu.ucalgary.oop.exception.InventoryException;
import edu.ucalgary.oop.service.InventoryService;
import edu.ucalgary.oop.service.OrderService;

import java.util.Scanner;

public class ConsoleController {
    private final InventoryService inventoryService;
    private final OrderService orderService;
    private final Scanner scanner;

    public ConsoleController(InventoryService inventoryService, OrderService orderService) {
        this.inventoryService = inventoryService;
        this.orderService = orderService;
        this.scanner = new Scanner(System.in);
    }

    public void startInteraction() {
        boolean continueInteraction = true;
        while (continueInteraction) {
            System.out.println("Welcome to the Furniture Ordering System");
            System.out.println("Please enter the furniture category: (e.g. chair, table, lamp or filing)");
            String category = scanner.nextLine().toLowerCase();

            System.out.println("Please enter the furniture type: (e.g. mesh, task, small, swing arm, etc.)");
            String type = scanner.nextLine().toLowerCase();

            System.out.println("Please enter the number of items:");
            int numItems = Integer.parseInt(scanner.nextLine());

            // Call to service layer to handle the business logic
            String orderConfirmation = null;
            try {
                orderConfirmation = orderService.createOrder(category, type, numItems);
            } catch (InventoryException e) {
                System.out.println("An error occurred while processing the order: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println(orderConfirmation);

            // Check if the user wants to continue or exit
            System.out.println("Would you like to place another order? (yes/no)");
            String userChoice = scanner.nextLine();
            if ("no".equalsIgnoreCase(userChoice)) {
                continueInteraction = false;
            }
        }
    }
}
