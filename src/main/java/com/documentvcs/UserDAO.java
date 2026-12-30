
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean registerUser(String username, String email, String password)
            throws Exception {

        String checkSql = "SELECT user_id FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement check = con.prepareStatement(checkSql)) {

            check.setString(1, email);

            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    return false;
                }
            }

            String sql = "INSERT INTO users (username, email, password_hash) VALUES (?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                String hashedPassword = PasswordUtil.hashPassword(password);

                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, hashedPassword);

                return ps.executeUpdate() > 0;
            }
        }
    }

    // Get user ID using username
    public int getUserId(String username) throws Exception {

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }
        }

        return -1;
    }
}
