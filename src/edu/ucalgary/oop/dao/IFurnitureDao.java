package edu.ucalgary.oop.dao;

import edu.ucalgary.oop.exception.InventoryException;
import edu.ucalgary.oop.model.*;
import java.util.List;

public interface IFurnitureDao {
    Chair findChairById(String id) throws InventoryException;
    List<Chair> findAllChairs() throws InventoryException;
    List<Chair> findChairsByType(String type) throws InventoryException;

    Desk findDeskById(String id) throws InventoryException;
    List<Desk> findAllDesks() throws InventoryException;
    List<Desk> findDesksByType(String type) throws InventoryException;

    Filing findFilingById(String id) throws InventoryException;
    List<Filing> findAllFilings() throws InventoryException;
    List<Filing> findFilingsByType(String type) throws InventoryException;

    Lamp findLampById(String id) throws InventoryException;
    List<Lamp> findAllLamps() throws InventoryException;
    List<Lamp> findLampsByType(String type) throws InventoryException;

    void delete(FurnitureItem furnitureItem);

    default boolean parseYesNo(String input) {
        String lowerCaseInput = input.toLowerCase();
        if (lowerCaseInput.equals("yes") || lowerCaseInput.equals("y")) {
            return true;
        } else if (lowerCaseInput.equals("no") || lowerCaseInput.equals("n")) {
            return false;
        } else {
            throw new IllegalArgumentException("Invalid input: " + input);
        }
    }

    List<FurnitureItem> findFurnitureByType(String category, String type) throws InventoryException;
}
