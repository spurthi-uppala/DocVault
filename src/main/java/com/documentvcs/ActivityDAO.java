
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ActivityDAO {

    // Save a user activity
    public void logActivity(int userId, int documentId,
                            String action) throws Exception {

        String sql = """
            INSERT INTO activities (user_id, document_id, action)
            VALUES (?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, documentId);
            ps.setString(3, action);

            ps.executeUpdate();
        }
    }

    // Retrieve activity history
    public List<String[]> getActivities(int userId)
            throws Exception {

        List<String[]> activities = new ArrayList<>();

        String sql = """
            SELECT d.document_name, a.action, a.activity_time
            FROM activities a
            JOIN documents d ON a.document_id = d.document_id
            WHERE a.user_id = ?
            ORDER BY a.activity_time DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String[] activity = {
                        rs.getString("document_name"),
                        rs.getString("action"),
                        rs.getString("activity_time")
                    };

                    activities.add(activity);
                }
            }
        }

        return activities;
    }
}
