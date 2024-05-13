/**
 @author Md Ishrak Mashroor <a href="mailto:mdishrak.mashroor@ucalgary.ca">mdishrak.mashroor@ucalgary.ca</a>
 @author Nita Das <a href="mailto:nita.das@ucalgary.ca">nita.das@ucalgary.ca</a>


 Group 18 - other members:  Md Ishrak Mashroor (30126511), Nita Das (30125005)

 @version       12.0
 @since         1.0
 */

/*package edu.ucalgary.oop.test;

public class InventoryServiceTest {

}
import edu.ucalgary.oop.dao.IFurnitureDao;
import edu.ucalgary.oop.model.FurnitureItem;
import edu.ucalgary.oop.service.InventoryService;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

public class InventoryServiceTest {

    private IFurnitureDao furnitureDao;
    private InventoryService inventoryService;

    @Before
    public void setUp() {
        furnitureDao = mock(IFurnitureDao.class);
        inventoryService = new InventoryService(furnitureDao);
    }


    @Test
    public void testCheckInventoryWhenItemsInStock() {

        // Arrange
        when(furnitureDao.findFurnitureByType(anyString())).thenReturn(Arrays.asList(new FurnitureItem()));

        // Act
        List<FurnitureItem> result = inventoryService.checkInventory("Chair");

        // Assert
        assertFalse(result.isEmpty());
    }

    @Test
    public void testCheckInventoryWhenNoItemsInStock() {
        // Arrange
        when(furnitureDao.findFurnitureByType(anyString())).thenReturn(Arrays.asList());

        // Act
        List<FurnitureItem> result = inventoryService.checkInventory("Chair");

        // Assert
        assertTrue(result.isEmpty());
    }
}
*/
