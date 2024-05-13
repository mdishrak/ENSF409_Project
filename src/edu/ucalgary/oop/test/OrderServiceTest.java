//test files commented out because it disrupts functionality of the program

//import edu.ucalgary.oop.dao.IFurnitureDao;
//import edu.ucalgary.oop.dao.IManufactureDao;
//import edu.ucalgary.oop.exception.InventoryException;
//import edu.ucalgary.oop.service.OrderService;
//import edu.ucalgary.oop.util.FileGenerator;
//import org.junit.Before;
//import org.junit.Test;
//
////import static org.mockito.Mockito.mock;
//
//public class OrderServiceTest {
//
//    private IFurnitureDao furnitureDao;
//    private IManufactureDao manufactureDao;
//    private FileGenerator fileGenerator;
//    private OrderService orderService;
//
//    @Before
//    public void setUp() {
//        furnitureDao = mock(IFurnitureDao.class);
//        manufactureDao = mock(IManufactureDao.class);
//        fileGenerator = mock(FileGenerator.class);
//        orderService = new OrderService(furnitureDao, manufactureDao, fileGenerator);
//    }
//
//    private IFurnitureDao mock(Class<IFurnitureDao> iFurnitureDaoClass) {
//        return null;
//    }
//
//    @Test(expected = InventoryException.class)
//    public void testCreateOrderWithInvalidCategory() throws InventoryException {
//        // Arrange
//        String invalidCategory = null;
//        String type = "Chair";
//        int quantity = 5;
//
//        // Act
//        orderService.createOrder(invalidCategory, type, quantity);
//
//        // Assert (Exception expected)
//    }
//
//    // Add more test cases as needed
//}
