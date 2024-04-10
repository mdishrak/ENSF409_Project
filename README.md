# Furniture Ordering System

This project is a Furniture Ordering System implemented in Java. It allows users to place orders for different types of furniture and handles the inventory management.

## src Files

## developed using PostgreSQL


##     static final String URL = "jdbc:postgresql://localhost:5432/inventory";
##   static final String USER = "oop";
##    static final String PASSWORD = "ucalgary";

### Main Folder

Contains all source files for operating the application.

#### Main.java
- The entry point of the application.
- Establishes the database connection and starts the user interaction.

#### util/DatabaseConnection.java
- Manages the database connection.
- Opens and closes the database connection and checks if the connection is active.

#### controller/ConsoleController.java
- Handles the user interaction.
- Prompts the user to enter the furniture category, type, and number of items and passes the user input to the order service to create an order.

#### dao/FurnitureDaoImpl.java and dao/ManufactureDaoImpl.java
- Implementations of the data access objects for the furniture and manufacture entities.
- Interact with the database to fetch and manipulate data related to the furniture and manufacture entities.

#### service/InventoryService.java and service/OrderService.java
- Services for managing the inventory and orders.
- Handle the business logic related to the inventory and orders.


## How to Run from Terminal

1. Compile the project: Navigate to the root directory of your project in the terminal and run the following command to compile your Java files into bytecode:

2. ```bash
 javac -d bin src/**/*.java

3. java -cp bin edu.ucalgary.oop.Main





### Test Folder

Contains all testing files for validating the application.

#### test/OrderServiceTest.java
- Contains tests for the OrderService class.
- Tests the createOrder method with valid and invalid inputs.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Run the Main.java file to start the application.
3. Follow the prompts in the console to place orders.

## How to Test

1. Open the project in IntelliJ IDEA.
2. Run the OrderServiceTest.java file to run the tests.