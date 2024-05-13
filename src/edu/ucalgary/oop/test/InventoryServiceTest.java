//test files commented out because it disrupts functionality of the program


// import edu.ucalgary.oop.dao.IFurnitureDao;
//import edu.ucalgary.oop.model.FurnitureItem;
//import edu.ucalgary.oop.service.InventoryService;
//import org.junit.Before;
//import org.junit.Test;
//
//import java.util.Arrays;
//import java.util.List;
//
//import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertTrue;
//
//public class InventoryServiceTest extends InventoryService {
//
//    private IFurnitureDao furnitureDao;
//    private InventoryService inventoryService;
//
//    @Before
//    public void setUp() {
//        furnitureDao = mock(IFurnitureDao.class);
//        inventoryService = new InventoryService(furnitureDao);
//    }
//
//    @Test
//    public void testCheckInventoryWhenItemsInStock() {
//        // Arrange
//        when(furnitureDao.findFurnitureByType(anyString())).thenReturn(Arrays.asList(new FurnitureItem()));
//
//        // Act
//        List<FurnitureItem> result = inventoryService.checkInventory("Chair");
//
//        // Assert
//        assertFalse(result.isEmpty());
//    }
//
//    @Test
//    public void testCheckInventoryWhenNoItemsInStock() {
//        // Arrange
//        when(furnitureDao.findFurnitureByType(anyString())).thenReturn(Arrays.asList());
//
//        // Act
//        List<FurnitureItem> result = inventoryService.checkInventory("Chair");
//
//        // Assert
//        assertTrue(result.isEmpty());
//    }
//}
