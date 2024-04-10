package edu.ucalgary.oop.dao;

import edu.ucalgary.oop.model.Manufacturer;
import java.util.List;

public interface IManufactureDao {
    Manufacturer findManufacturerById(String manuId);
    List<Manufacturer> findAllManufacturers();

}
