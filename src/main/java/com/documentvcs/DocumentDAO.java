
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DocumentDAO {

    public boolean saveDocument(String username, String name,
                                String content, String comment)
                                throws Exception {

        String findUser = "SELECT user_id FROM users WHERE username = ?";

        String insertDocument =
            "INSERT INTO documents (user_id, document_name) VALUES (?, ?)";

        String insertVersion =
            "INSERT INTO versions (document_id, version_number, content, comment) VALUES (?, 1, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int userId;

                try (PreparedStatement ps = con.prepareStatement(findUser)) {
                    ps.setString(1, username);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new Exception("User not found!");
                        }

                        userId = rs.getInt("user_id");
                    }
                }

                int documentId;

                try (PreparedStatement ps = con.prepareStatement(
                        insertDocument,
                        PreparedStatement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, userId);
                    ps.setString(2, name);
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new Exception("Document ID not generated!");
                        }

                        documentId = rs.getInt(1);
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(insertVersion)) {
                    ps.setInt(1, documentId);
                    ps.setString(2, content);
                    ps.setString(3, comment);
                    ps.executeUpdate();
                }
                String activitySql =
                "INSERT INTO activities (user_id, document_id, action) VALUES (?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(activitySql)) {
                ps.setInt(1, userId);
                ps.setInt(2, documentId);
                ps.setString(3, "Created Document");
                ps.executeUpdate();
            }

                con.commit();
                return true;

            } catch (Exception e) {
                con.rollback();
                throw e;
            }
        }
    }
}
