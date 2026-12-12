package com.example.motel.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import com.example.motel.models.database.DBConnect;
import com.example.motel.models.entities.Room;

public class RoomDAO {
    public ArrayList<Room> getAllRoom() {
        ArrayList<Room> arrRooms = new ArrayList<Room>();
        String querySQL = "select id, statusRoom from Rooms";

        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL);
                ResultSet resultSet = preparedStatement.executeQuery();) {
            while (resultSet.next()) {
                Room room = new Room();
                room.setId(resultSet.getInt("id"));
                room.setStatus(resultSet.getString("statusRoom"));

                arrRooms.add(room);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arrRooms;
    }

    public ArrayList<Room> getAvaiableRoom() {
        ArrayList<Room> arrAvailableRooms = new ArrayList<>();
        String querySQL = "select id, statusRoom from Rooms where statusRoom = 'Trống'";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Room room = new Room();
                room.setId(resultSet.getInt("id"));
                room.setStatus(resultSet.getString("statusRoom"));

                arrAvailableRooms.add(room);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return arrAvailableRooms;
    }

    public boolean updateStatusRoom(int idRoom, String statusRoom) {
        String querySQL = "update Rooms set statusRoom = ? where id = ?";
        try (Connection connection = DBConnect.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(querySQL)) {
            preparedStatement.setString(1, statusRoom);
            preparedStatement.setInt(2, idRoom);
            int result = preparedStatement.executeUpdate();
            if (result > 0) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
