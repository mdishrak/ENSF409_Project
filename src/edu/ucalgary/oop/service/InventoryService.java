package edu.ucalgary.oop.service;

import edu.ucalgary.oop.dao.IFurnitureDao;
import edu.ucalgary.oop.model.FurnitureItem;

import java.util.List;

public class InventoryService {
    private final IFurnitureDao furnitureDao;

    public InventoryService(IFurnitureDao furnitureDao) {
        this.furnitureDao = furnitureDao;
    }

    public List<FurnitureItem> checkInventory(String type) {
        // Business logic to check inventory for a certain type of furniture
        return List.of();
    }

    public void updateInventory(List<FurnitureItem> itemsToOrder) {
        // Logic to update the inventory when an order is placed
    }

    // ... other methods as needed ...
}