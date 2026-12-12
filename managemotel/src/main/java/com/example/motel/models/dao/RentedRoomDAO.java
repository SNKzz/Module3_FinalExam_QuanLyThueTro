package com.example.motel.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import com.example.motel.models.database.DBConnect;
import com.example.motel.models.entities.RentedRoom;

public class RentedRoomDAO {
    public ArrayList<RentedRoom> getAllRentedRooms() {
        ArrayList<RentedRoom> arrRentedRooms = new ArrayList<>();
        String querySQL = "select * from RentedRooms";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL);
                ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                RentedRoom rentedRoom = getObjectFromResultSet(resultSet);
                arrRentedRooms.add(rentedRoom);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arrRentedRooms;
    }

    public ArrayList<RentedRoom> searchRentedRooms(String keyword) {
        ArrayList<RentedRoom> arrResult = new ArrayList<>();
        String keywordTrimmed = keyword.trim();
        String idKeywordPattern = "";
        if (keywordTrimmed.toUpperCase().startsWith("PT-")) {
            idKeywordPattern = "%" + keywordTrimmed.toUpperCase().substring(3) + "%";
        } else {
            idKeywordPattern = "%" + keywordTrimmed + "%";

        }

        String otherKeywordPattern = "%" + keyword.trim() + "%";

        String querySQL = "select * from RentedRooms "
                + "where nameRenter like ? "
                + " or phone like ? "
                + " or nameApprover like ?"
                + " or cast(idRoom as char) like ? "
                + " or lpad(cast(idRoom as char), 3 , '0') like ?";

        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setString(1, otherKeywordPattern);
            preparedStatement.setString(2, otherKeywordPattern);
            preparedStatement.setString(3, otherKeywordPattern);
            preparedStatement.setString(4, idKeywordPattern);
            preparedStatement.setString(5, idKeywordPattern);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    RentedRoom rentedRoom = getObjectFromResultSet(resultSet);
                    arrResult.add(rentedRoom);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arrResult;
    }

    public boolean addRentedRoom(RentedRoom rentedRoom) {
        String querySQL = "insert into RentedRooms(idRoom, nameRenter, phone, dateStart, paymentMethod, note, nameApprover) "
                + "values(?, ? , ? , ? , ?, ?, ?)";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setInt(1, rentedRoom.getIdRoom());
            preparedStatement.setString(2, rentedRoom.getNameRenter());
            preparedStatement.setString(3, rentedRoom.getPhone());
            preparedStatement.setObject(4, rentedRoom.getDateStart());
            preparedStatement.setString(5, rentedRoom.getPaymentMethod());
            preparedStatement.setString(6, rentedRoom.getNote());
            preparedStatement.setString(7, rentedRoom.getNameApprover());

            int result = preparedStatement.executeUpdate();
            if (result > 0) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteRentedRoom(ArrayList<Integer> arrDeleted) {
        int deletedRecords = 0;
        if (arrDeleted == null || arrDeleted.isEmpty()) {
            return false;
        } else {
            for (int i = 0; i < arrDeleted.size(); i++) {
                String querySQL = "delete from RentedRooms where id = " + arrDeleted.get(i);
                try (Connection connection = DBConnect.getConnection();
                        PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
                    if (preparedStatement.executeUpdate() > 0) {
                        deletedRecords++;
                    }

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        if (deletedRecords > 0) {
            return true;
        }
        return false;
    }

    public RentedRoom getObjectFromResultSet(ResultSet resultSet) throws SQLException {
        RentedRoom rentedRoom = new RentedRoom();
        rentedRoom.setId(resultSet.getInt("id"));
        rentedRoom.setIdRoom(resultSet.getInt("idRoom"));
        rentedRoom.setNameRenter(resultSet.getString("nameRenter"));
        rentedRoom.setPhone(resultSet.getString("phone"));
        rentedRoom.setDateStart(resultSet.getObject("dateStart", LocalDate.class));
        rentedRoom.setPaymentMethod(resultSet.getString("paymentMethod"));
        rentedRoom.setNote(resultSet.getString("note"));
        rentedRoom.setNameApprover(resultSet.getString("nameApprover"));
        return rentedRoom;
    }

    public RentedRoom getRentedRoomById(int id) {
        String querySQL = "select id, idRoom, nameRenter, phone, dateStart, paymentMethod, note, nameApprover FROM RentedRooms where id = ?";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    RentedRoom r = new RentedRoom();
                    r.setId(resultSet.getInt("id"));
                    r.setIdRoom(resultSet.getInt("idRoom"));
                    r.setNameRenter(resultSet.getString("nameRenter"));
                    r.setPhone(resultSet.getString("phone"));
                    if (resultSet.getDate("dateStart") != null) {
                        r.setDateStart(resultSet.getDate("dateStart").toLocalDate());
                    }
                    r.setPaymentMethod(resultSet.getString("paymentMethod"));
                    r.setNote(resultSet.getString("note"));
                    r.setNameApprover(resultSet.getString("nameApprover"));
                    return r;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateRentedRoom(RentedRoom rental) {
        String querySQL = "update RentedRooms set nameRenter = ?, phone = ?, dateStart = ?, paymentMethod = ?, note = ?, nameApprover = ? where id = ?";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setString(1, rental.getNameRenter());
            preparedStatement.setString(2, rental.getPhone());
            preparedStatement.setDate(3,
                    rental.getDateStart() != null ? java.sql.Date.valueOf(rental.getDateStart()) : null);
            preparedStatement.setString(4, rental.getPaymentMethod());
            preparedStatement.setString(5, rental.getNote());
            preparedStatement.setString(6, rental.getNameApprover());
            preparedStatement.setInt(7, rental.getId());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean syncApproverName(String oldApproverName, String newApproverName) {
        if (newApproverName == null || newApproverName.trim().isEmpty()) {
            return false;
        }
        String cleanNewName = newApproverName.trim();
        String cleanOldName = oldApproverName != null ? oldApproverName.trim() : "";

        String querySQL = "UPDATE RentedRooms SET nameApprover = ? WHERE TRIM(nameApprover) = ?";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setString(1, cleanNewName);
            preparedStatement.setString(2, cleanOldName);
            int updatedRows = preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
