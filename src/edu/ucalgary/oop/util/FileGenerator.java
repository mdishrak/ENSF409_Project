package edu.ucalgary.oop.util;

import edu.ucalgary.oop.model.FurnitureItem;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileGenerator {

    public String generateOrderString(List<FurnitureItem> items, String facultyName, String contact, String date, String originalRequest) {
        StringBuilder orderForm = new StringBuilder();

        orderForm.append("Furniture Order Form\n");
        orderForm.append("Faculty Name: ").append(facultyName).append("\n");
        orderForm.append("Contact: ").append(contact).append("\n");
        orderForm.append("Date: ").append(date).append("\n");
        orderForm.append("Original Request: ").append(originalRequest).append("\n");
        orderForm.append("Items Ordered\n");

        for (FurnitureItem item : items) {
            orderForm.append("ID: ").append(item.getId()).append("\n");
        }

        int totalPrice = items.stream().mapToInt(FurnitureItem::getPrice).sum();
        orderForm.append("Total Price: $").append(totalPrice).append("\n");

        return orderForm.toString();
    }


    // This method generates a text file with the order details
    public static void generateTextFile(String orderDetails, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(orderDetails);
            writer.flush();
        }
        // IOException is thrown to the calling method to handle
    }
}
