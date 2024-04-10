package edu.ucalgary.oop.dao;

import edu.ucalgary.oop.exception.InventoryException;
import edu.ucalgary.oop.model.*;
import edu.ucalgary.oop.util.DatabaseConnection;
import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class FurnitureDaoImpl implements IFurnitureDao {
    private final DatabaseConnection databaseConnection;

    public FurnitureDaoImpl(DatabaseConnection databaseConnection) {
        this.databaseConnection = databaseConnection;
    }

    /**
     * @param id the id number of the chair in inventory.sql
     * @return the chair with the given id inventory.sql
     */
    @Override
    public Chair findChairById(String id) throws InventoryException {
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM chair WHERE id = ?"
            );
            preparedStatement.setString(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String chairId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean arms = parseYesNo(resultSet.getString("arms"));
                boolean seat = parseYesNo(resultSet.getString("seat"));
                boolean cushion = parseYesNo(resultSet.getString("cushion"));

                return new Chair(chairId, type, price, manuId, legs, arms, seat, cushion);
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find chair by id");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }
        return null;
    }

    /**
     * @return a list of all chairs
     */
    @Override
    public List<Chair> findAllChairs() throws InventoryException {
        List<Chair> chairs = new ArrayList<>();
        ResultSet resultSet = null;
        Statement statement = null;

        try {  // try to connect to the database and get all the chairs
            Connection connection = databaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM chair");

            while (resultSet.next()) {
                String chairId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean arms = parseYesNo(resultSet.getString("arms"));
                boolean seat = parseYesNo(resultSet.getString("seat"));
                boolean cushion = parseYesNo(resultSet.getString("cushion"));

                chairs.add(new Chair(chairId, type, price, manuId, legs, arms, seat, cushion));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find all chairs");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return chairs;
    }

    /**
     * @param type the type of the chair
     * @return  a list of chairs with the given type
     */
    @Override
    public List<Chair> findChairsByType(String type) throws InventoryException {
        String typeCapitalized = type.substring(0, 1).toUpperCase() + type.substring(1);
        List<Chair> chairs = new ArrayList<>();
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try { // try to connect to the database and get all the chairs with the given type
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM chair WHERE type = ?");
            preparedStatement.setString(1, typeCapitalized);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) { // add the chairs to the list
                String chairId = resultSet.getString("id");
                String chairType = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean arms = parseYesNo(resultSet.getString("arms"));
                boolean seat = parseYesNo(resultSet.getString("seat"));
                boolean cushion = parseYesNo(resultSet.getString("cushion"));

                chairs.add(new Chair(chairId, chairType, price, manuId, legs, arms, seat, cushion));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new InventoryException("Failed to find chairs by type");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return chairs;
    }

    /**
     * @param id the id of the desk
     * @return the desk with the given id
     */
    @Override
    public Desk findDeskById(String id) throws InventoryException { // find the desk by id
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try { // try to connect to the database and get the desk with the given id
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM desk WHERE id = ?"
            );
            preparedStatement.setString(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String deskId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean top = parseYesNo(resultSet.getString("top"));
                boolean drawer = parseYesNo(resultSet.getString("drawer"));

                return new Desk(deskId, type, price, manuId, legs, top, drawer);
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find chair by id");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }
        return null;
    }

    @Override
    public List<Desk> findAllDesks() throws InventoryException { // find all the desks
                                                                 // throws exception if it fails
        List<Desk> desks = new ArrayList<>();
        ResultSet resultSet = null;
        Statement statement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM desk");

            while (resultSet.next()) {
                String deskId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean top = parseYesNo(resultSet.getString("top"));
                boolean drawer = parseYesNo(resultSet.getString("drawer"));

                desks.add(new Desk(deskId, type, price, manuId, legs, top, drawer));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find all desks");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return desks;
    }

    /**
     * @param type
     * @return
     */
    @Override
    public List<Desk> findDesksByType(String type) throws InventoryException {
        String typeCapitalized = type.substring(0, 1).toUpperCase() + type.substring(1);
        List<Desk> desks = new ArrayList<>();
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM desk WHERE type = ?");
            preparedStatement.setString(1, typeCapitalized);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String deskId = resultSet.getString("id");
                String deskType = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean legs = parseYesNo(resultSet.getString("legs"));
                boolean top = parseYesNo(resultSet.getString("top"));
                boolean drawer = parseYesNo(resultSet.getString("drawer"));

                desks.add(new Desk(deskId, deskType, price, manuId, legs, top, drawer));
            }
        } catch (SQLException e) {
            e.printStackTrace();
//            throw new InventoryException("Failed to find desks by type");
//            throw new InventoryException("Failed to find desks by type");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return desks;
    }
    /**
     * @param id the id of the filing
     * @return the filing with the given id
     */
    @Override
    public Filing findFilingById(String id) throws InventoryException { // find all the filing cabinets
        // throws exception if it fails
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM filing WHERE id = ?"
            );
            preparedStatement.setString(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String filingId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean rails = parseYesNo(resultSet.getString("rails"));
                boolean drawers = parseYesNo(resultSet.getString("drawers"));
                boolean cabinet = parseYesNo(resultSet.getString("cabinet"));

                return new Filing(filingId, type, price, manuId, rails, drawers, cabinet);
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find filing by id");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }
        return null;
    }

    @Override
    public List<Filing> findAllFilings() throws InventoryException {
        List<Filing> filings = new ArrayList<>();
        ResultSet resultSet = null;
        Statement statement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM filing");

            while (resultSet.next()) {
                String filingId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean rails = parseYesNo(resultSet.getString("rails"));
                boolean drawers = parseYesNo(resultSet.getString("drawers"));
                boolean cabinet = parseYesNo(resultSet.getString("cabinet"));

                filings.add(new Filing(filingId, type, price, manuId, rails, drawers, cabinet));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find all filings");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return filings;
    }

    /**
     * @param type  the type of the filing
     * @return a list of filings with the given type
     */
    @Override
    public List<Filing> findFilingsByType(String type) throws InventoryException {
        String typeCapitalized = type.substring(0, 1).toUpperCase() + type.substring(1);
        List<Filing> filings = new ArrayList<>();
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM filing WHERE type = ?");
            preparedStatement.setString(1, typeCapitalized);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String filingId = resultSet.getString("id");
                String filingType = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean rails = parseYesNo(resultSet.getString("rails"));
                boolean drawers = parseYesNo(resultSet.getString("drawers"));
                boolean cabinet = parseYesNo(resultSet.getString("cabinet"));

                filings.add(new Filing(filingId, filingType, price, manuId, rails, drawers, cabinet));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find filings by type");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return filings;
    }

    /**
     * @param id    the id of the lamp
     * @return the lamp with the given id
     */
    @Override
    public Lamp findLampById(String id) throws InventoryException {
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement(
                    "SELECT * FROM lamp WHERE id = ?"
            );
            preparedStatement.setString(1, id);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String lampId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean base = parseYesNo(resultSet.getString("base"));
                boolean bulb = parseYesNo(resultSet.getString("bulb"));

                return new Lamp(lampId, type, price, manuId, base, bulb);
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find lamp by id");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }
        return null;
    }

    /**
     * @return
     */
    @Override
    public List<Lamp> findAllLamps() throws InventoryException {
        List<Lamp> lamps = new ArrayList<>();
        ResultSet resultSet = null;
        Statement statement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM lamp");

            while (resultSet.next()) {
                String lampId = resultSet.getString("id");
                String type = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean base = parseYesNo(resultSet.getString("base"));
                boolean bulb = parseYesNo(resultSet.getString("bulb"));

                lamps.add(new Lamp(lampId, type, price, manuId, base, bulb));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find all lamps");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return lamps;
    }

    /**
     * @param type
     * @return
     */
    @Override
    public List<Lamp> findLampsByType(String type) throws InventoryException {
        String typeCapitalized = type.substring(0, 1).toUpperCase() + type.substring(1);
        List<Lamp> lamps = new ArrayList<>();
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;

        try {
            Connection connection = databaseConnection.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM lamp WHERE type = ?");
            preparedStatement.setString(1, typeCapitalized);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String lampId = resultSet.getString("id");
                String lampType = resultSet.getString("type");
                int price = resultSet.getInt("price");
                String manuId = resultSet.getString("manuid");
                boolean base = parseYesNo(resultSet.getString("base"));
                boolean bulb = parseYesNo(resultSet.getString("bulb"));

                lamps.add(new Lamp(lampId, lampType, price, manuId, base, bulb));
            }
        } catch (SQLException e) {
            throw new InventoryException("Failed to find lamps by type");
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                throw new InventoryException("Failed to close resources");
            }
        }

        return lamps;
    }

    /**
     * @param furnitureItem
     */
    @Override
    public void delete(FurnitureItem furnitureItem) {

    }

    @Override
    public List<FurnitureItem> findFurnitureByType(String category, String type) throws InventoryException {
        switch (category) {
            case "chair":
                return new ArrayList<>(findChairsByType(type));
            case "desk":
                return new ArrayList<>(findDesksByType(type));
            case "filing":
                return new ArrayList<>(findFilingsByType(type));
            case "lamp":
                return new ArrayList<>(findLampsByType(type));
            default:
                throw new InventoryException("Invalid category: " + category);
        }
    }
}
