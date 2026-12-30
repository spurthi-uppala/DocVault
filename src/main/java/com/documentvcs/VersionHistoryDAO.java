
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VersionHistoryDAO {

    public List<String[]> getVersionHistory(int documentId)
            throws Exception {

        List<String[]> versions = new ArrayList<>();

        String sql = """
            SELECT version_id, version_number, comment, created_at
            FROM versions
            WHERE document_id = ?
            ORDER BY version_number DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, documentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] version = {
                        rs.getString("version_id"),
                        rs.getString("version_number"),
                        rs.getString("comment"),
                        rs.getString("created_at")
                    };

                    versions.add(version);
                }
            }
        }

        return versions;
    }
}
