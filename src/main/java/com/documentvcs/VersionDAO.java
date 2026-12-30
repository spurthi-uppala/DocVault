
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VersionDAO {

    public boolean saveNewVersion(int documentId,
                                  String content,
                                  String comment) throws Exception {

        String getVersion =
            "SELECT MAX(version_number) FROM versions WHERE document_id = ?";

        String getUser =
            "SELECT user_id FROM documents WHERE document_id = ?";

        String insertVersion =
            "INSERT INTO versions (document_id, version_number, content, comment) VALUES (?, ?, ?, ?)";

        String insertActivity =
            "INSERT INTO activities (user_id, document_id, action) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Get document owner's user ID
                int userId;

                try (PreparedStatement ps = con.prepareStatement(getUser)) {
                    ps.setInt(1, documentId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new Exception("Document not found!");
                        }

                        userId = rs.getInt("user_id");
                    }
                }

                // Get next version number
                int nextVersion = 1;

                try (PreparedStatement ps = con.prepareStatement(getVersion)) {
                    ps.setInt(1, documentId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            nextVersion = rs.getInt(1) + 1;
                        }
                    }
                }

                // Insert new version
                try (PreparedStatement ps = con.prepareStatement(insertVersion)) {
                    ps.setInt(1, documentId);
                    ps.setInt(2, nextVersion);
                    ps.setString(3, content);
                    ps.setString(4, comment);

                    ps.executeUpdate();
                }

                // Record activity
                try (PreparedStatement ps = con.prepareStatement(insertActivity)) {
                    ps.setInt(1, userId);
                    ps.setInt(2, documentId);
                    String action;

                    if (comment.startsWith("Restored from Version")) {
                        action = "Restored Version " +
                                comment.substring("Restored from Version ".length());
                    } else {
                        action = "Saved New Version " + nextVersion;
                    }

                    ps.setString(3, action);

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
