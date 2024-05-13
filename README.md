# Furniture Ordering System (By Ishrak)

This project is a Furniture Ordering System implemented in Java. It allows users to place orders for different types of furniture and handles the inventory management.

## src Files



## developed using IntelliJ IDE in correspondence to PostgreSQL to visualise and access database


##     static final String URL = "jdbc:postgresql://localhost:5432/inventory";
##   static final String USER = "oop";
##    static final String PASSWORD = "ucalgary";

### Main Folder Directory -> ENSF409_Project/src/ edu.ucalgary.oop (By Ishrak)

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


## compiled & run using intelliJ IDE on home-device

### UML representation: (Also uploaded in ENSF_Projecr directory)  { (By Ishrak) } 
![UML](https://github.com/mdishrak/ENSF409_Project/assets/101423584/86a2dfa9-bbf0-4a44-ab13-660adb09bc4c)



## How to Run Using IntlliJ IDE (By Ishrak)

1. Open the project in IntelliJ IDEA.
2. Run the Main.java file to start the application.
3. Follow the prompts in the console to and click submit place orders.
4. Outputs will be updated in an orderform.txt in the same directory where 'src' is present 

## How to Run Using terminal on MacOS / Linux (By Ishrak)
1. cd  path/ to /src directory
2. run this command to compile:

        javac -d ../out edu/ucalgary/oop/*.java edu/ucalgary/oop/controller/*.java edu/ucalgary/oop/dao/*.java edu/ucalgary/oop/enums/*.java edu/ucalgary/oop/exception/*.java edu/ucalgary/oop/GUI/*.java edu/ucalgary/oop/model/*.java edu/ucalgary/oop/service/*.java edu/ucalgary/oop/util/*.java

3.Run the project:  
        
        java -cp ../out:../lib/postgresql-42.7.3.jar edu.ucalgary.oop.Main
    
## How to Run Using cmd on Windows (By Ishrak)
1. cd  path/ to /src directory
2. run this command to compile:

        javac -d ../out edu/ucalgary/oop/*.java edu/ucalgary/oop/controller/*.java edu/ucalgary/oop/dao/*.java edu/ucalgary/oop/enums/*.java edu/ucalgary/oop/exception/*.java edu/ucalgary/oop/GUI/*.java edu/ucalgary/oop/model/*.java edu/ucalgary/oop/service/*.java edu/ucalgary/oop/util/*.java

3.Run the project:  
       
       java -cp ../out;../lib/postgresql-42.7.3.jar edu.ucalgary.oop.Main

         



### Test Folder (By Nita)

Contains all testing files for validating the application.

#How to run test (by Nita): 



#### test/OrderServiceTest.java
- Contains tests for the OrderService class.
- Tests the createOrder method with valid and invalid inputs.


