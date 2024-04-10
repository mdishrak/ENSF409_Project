package edu.ucalgary.oop.service;

import edu.ucalgary.oop.dao.IFurnitureDao;
import edu.ucalgary.oop.dao.IManufactureDao;
import edu.ucalgary.oop.exception.InventoryException;
import edu.ucalgary.oop.model.FurnitureItem;
import edu.ucalgary.oop.util.FileGenerator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrderService {
    private final IFurnitureDao furnitureDao;
    private final IManufactureDao manufactureDao;
    private final FileGenerator fileGenerator;

    public OrderService(IFurnitureDao furnitureDao, IManufactureDao manufactureDao, FileGenerator fileGenerator) {
        this.furnitureDao = furnitureDao;
        this.manufactureDao = manufactureDao;
        this.fileGenerator = fileGenerator;
    }

    public String createOrder(String category, String type, int quantity) throws InventoryException {
        // Validate user input
        if (category == null || type == null || quantity <= 0) {
            return "Invalid input. Please check the category, type, and quantity.";
        }

        // Search available furniture
        List<FurnitureItem> availableItems = furnitureDao.findFurnitureByType(category, type);
        if (availableItems.isEmpty()) {
            return "No available furniture of the specified type.";
        }

        // Calculate cheapest combination
        List<FurnitureItem> selectedItems = calculateCheapestCombination(availableItems, quantity);
        if (selectedItems.size() < quantity) {
            // Not enough inventory, find and list suggested manufacturers
            return "Not enough inventory. Suggested manufacturers: " + getListOfManufacturers(availableItems);
        }

        // Generate order form
        String orderForm = fileGenerator.generateOrderString(
                selectedItems,
                "ENSF",
                "Julius Caesar",
                "03/15/2022",
                type + " " + category + ", " + quantity
        );

        // Update inventory
        for (FurnitureItem item : selectedItems) {
            furnitureDao.delete(item);
        }

        try {
            FileGenerator.generateTextFile(orderForm, "orderform.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Return order details
        return "Order created successfully! Order details: " + orderForm;
    }

    private List<FurnitureItem> calculateCheapestCombination(List<FurnitureItem> availableItems, int quantity) {
        // Sort the available items by price in ascending order
        availableItems.sort(Comparator.comparingInt(FurnitureItem::getPrice));

        // Select the first 'quantity' items from the sorted list
        if (availableItems.size() >= quantity) {
            return availableItems.subList(0, quantity);
        } else {
            // If there are not enough items, return all available items
            return availableItems;
        }
    }

    private String getListOfManufacturers(List<FurnitureItem> furnitureItems) {
        List<String> manuIds = new ArrayList<>();
        for (FurnitureItem item : furnitureItems) {
            manuIds.add(item.getManuId());
        }
        StringBuilder sb = new StringBuilder();
        for (String id : manuIds) {
            sb.append(manufactureDao.findManufacturerById(id)).append(", ");
        }
        return sb.toString();
    }
}
