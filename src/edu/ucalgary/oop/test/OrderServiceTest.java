//package edu.ucalgary.oop.test;
//
//import edu.ucalgary.oop.exception.InventoryException;
//import edu.ucalgary.oop.service.InventoryService;
//import edu.ucalgary.oop.service.OrderService;
//import org.junit.Before;
//import org.junit.Test;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertThrows;
//
//public class OrderServiceTest {
//    private InventoryService inventoryService;
//    private OrderService orderService;
//
//    @Before
//    public void setup() {
//        inventoryService = new InventoryService();
//        orderService = new OrderService(inventoryService);
//    }
//
//    @Test
//    public void testCreateOrder() {
//        String category = "chair";
//        String type = "mesh";
//        int numItems = 1;
//
//        String expectedOrderConfirmation = "Your order has been placed successfully!";
//        String actualOrderConfirmation = orderService.createOrder(category, type, numItems);
//
//        assertEquals(expectedOrderConfirmation, actualOrderConfirmation);
//    }
//
//    @Test(expected = InventoryException.class)
//    public void testCreateOrderWithInvalidCategory() {
//        String category = "invalid";
//        String type = "mesh";
//        int numItems = 1;
//
//        orderService.createOrder(category, type, numItems);
//    }
//}