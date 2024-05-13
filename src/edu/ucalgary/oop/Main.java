/**
 @author Md Ishrak Mashroor <a href="mailto:mdishrak.mashroor@ucalgary.ca">mdishrak.mashroor@ucalgary.ca</a>
 @author Nita Das <a href="mailto:nita.das@ucalgary.ca">nita.das@ucalgary.ca</a>


 Group 18 - other members:  Md Ishrak Mashroor (30126511), Nita Das (30125005)

 @version       12.0
 @since         1.0
 */


package edu.ucalgary.oop;

import edu.ucalgary.oop.controller.ConsoleController;
import edu.ucalgary.oop.dao.FurnitureDaoImpl;
import edu.ucalgary.oop.dao.IFurnitureDao;
import edu.ucalgary.oop.dao.IManufactureDao;
import edu.ucalgary.oop.dao.ManufactureDaoImpl;
import edu.ucalgary.oop.service.InventoryService;
import edu.ucalgary.oop.service.OrderService;
import edu.ucalgary.oop.util.DatabaseConnection;
import edu.ucalgary.oop.util.FileGenerator;
import edu.ucalgary.oop.GUI.MainGui;  // import GUI package ////////////////////////////////


public class Main {
    /* made sure to operate with correct user and pass. */
    static final String URL = "jdbc:postgresql://localhost:5432/inventory";
    static final String USER = "oop";
    static final String PASSWORD = "ucalgary";


    public static void main(String[] args) {
        try {
            DatabaseConnection connection = new DatabaseConnection(URL, USER, PASSWORD);
            connection.connect();
            IFurnitureDao furnitureDao = new FurnitureDaoImpl(connection);
            IManufactureDao manufactureDao = new ManufactureDaoImpl(connection);
            InventoryService inventoryService = new InventoryService(furnitureDao);
            OrderService orderService = new OrderService(furnitureDao, manufactureDao, new FileGenerator());
//            ConsoleController controller = new ConsoleController(inventoryService, orderService);
//            controller.startInteraction();


            ////////////////////////////////////////// added GUI //////////////////////////////////////////


            // Create an instance of MainGui on the EDT
            javax.swing.SwingUtilities.invokeLater(() -> {
                MainGui gui = new MainGui();
                gui.display();

            // Start interaction in a new thread
            new Thread(() -> {
                ConsoleController controller = new ConsoleController(inventoryService, orderService, gui);
                controller.startInteraction();
            }).start();

            });
            ////////////////////////////////////////////////////////////////////////////////////////////////


        } catch (Exception e) {
            e.printStackTrace();
            // Handle exceptions such as connection errors here
        }
    }
}

