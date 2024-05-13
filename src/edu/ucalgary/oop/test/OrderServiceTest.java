/**
 @author Md Ishrak Mashroor <a href="mailto:mdishrak.mashroor@ucalgary.ca">mdishrak.mashroor@ucalgary.ca</a>
 @author Nita Das <a href="mailto:nita.das@ucalgary.ca">nita.das@ucalgary.ca</a>


 Group 18 - other members:  Md Ishrak Mashroor (30126511), Nita Das (30125005)

 @version       12.0
 @since         1.0
 */
/*
package edu.ucalgary.oop.test;public class OrderServiceTest {
}

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import edu.ucalgary.oop.dao.IFurnitureDao;
import edu.ucalgary.oop.model.FurnitureItem;
import edu.ucalgary.oop.service.InventoryService;

public class InventoryServiceTest {

    private IFurnitureDao furnitureDaoMock;
    private InventoryService inventoryService;

    @Before
    public void setUp() {
        furnitureDaoMock = mock(IFurnitureDao.class);
        inventoryService = new InventoryService(furnitureDaoMock);
    }

    @Test
    public void testCheckInventory() {
        // Mock data
        List<FurnitureItem> mockItemList = Arrays.asList(
                new FurnitureItem("Chair", 10),
                new FurnitureItem("Table", 5)
        );

        // Mock behavior
        when(furnitureDaoMock.getInventory()).thenReturn(mockItemList);

        // Test
        List<FurnitureItem> result = inventoryService.checkInventory("Chair");

        // Verify
        assertEquals(10, result.get(0).getQuantity());
    }

    @Test
    public void testUpdateInventory() {
        // Mock data
        List<FurnitureItem> itemsToOrder = Arrays.asList(
                new FurnitureItem("Chair", 10),
                new FurnitureItem("Table", 5)
        );

        // Test
        inventoryService.updateInventory(itemsToOrder);

        // Verify
        verify(furnitureDaoMock, times(1)).updateInventory(itemsToOrder);
    }
}
*/
