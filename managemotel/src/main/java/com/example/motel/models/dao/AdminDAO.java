package com.example.motel.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.example.motel.models.database.DBConnect;
import com.example.motel.models.entities.Admin;

public class AdminDAO {
    public Admin login(String account, String password) {
        String querySQL = "select id, account, password, firstName, lastName, email, phone, address"
                + " from Admins where account = ? and password = ?";
        try (Connection con = DBConnect.getConnection();
                PreparedStatement preparedStatement = con.prepareStatement(querySQL);) {
            preparedStatement.setString(1, account);
            preparedStatement.setString(2, password);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    Admin admin = new Admin();
                    admin.setId(resultSet.getInt("id"));
                    admin.setAccount(resultSet.getString("account"));
                    admin.setPassword(resultSet.getString("password"));
                    admin.setFirstName(resultSet.getString("firstName"));
                    admin.setLastName(resultSet.getString("lastName"));
                    admin.setEmail(resultSet.getString("email"));
                    admin.setPhone(resultSet.getString("phone"));
                    admin.setAddress(resultSet.getString("address"));

                    return admin;
                }

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateProfile(Admin admin) {
        String sql = "update Admins set lastName = ?, firstName = ?, email = ?, phone = ?, address = ? where id = ?";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, admin.getLastName());
            ps.setString(2, admin.getFirstName());
            ps.setString(3, admin.getEmail());
            ps.setString(4, admin.getPhone());
            ps.setString(5, admin.getAddress());
            ps.setInt(6, admin.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePassword(int adminId, String newPassword) {
        String sql = "update Admins set password = ? where id = ?";
        try (Connection conn = DBConnect.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPassword);
            ps.setInt(2, adminId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
