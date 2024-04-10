package edu.ucalgary.oop.dao;

import edu.ucalgary.oop.model.Manufacturer;
import edu.ucalgary.oop.util.DatabaseConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
* here this class connects to the db and retrieves the manufacturer data
*  moreover it implements the IManufactureDao interface
* */

public class ManufactureDaoImpl implements IManufactureDao {
    private final DatabaseConnection connection;

    public ManufactureDaoImpl(DatabaseConnection connection) {
        this.connection = connection;
    }

    @Override
    public Manufacturer findManufacturerById(String manuId) {
        final String query = "SELECT * FROM manufacturer WHERE manuid = ?";
        try (PreparedStatement statement = connection.getConnection().prepareStatement(query)) {
            statement.setString(1, manuId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Manufacturer(
                        resultSet.getString("manuid"),
                        resultSet.getString("name"),
                        resultSet.getString("phone"),
                        resultSet.getString("province")
                );
            }
        } catch (SQLException e) {
            // Handle exception
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Manufacturer> findAllManufacturers() {
        List<Manufacturer> manufacturers = new ArrayList<>();
        final String query = "SELECT * FROM manufacturer";
        try (PreparedStatement statement = connection.getConnection().prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                manufacturers.add(new Manufacturer(
                        resultSet.getString("manuid"),
                        resultSet.getString("name"),
                        resultSet.getString("phone"),
                        resultSet.getString("province")
                ));
            }
        } catch (SQLException e) {
            // Handle exception
            e.printStackTrace();
        }
        return manufacturers;
    }

    // Implement additional methods as needed...
}
