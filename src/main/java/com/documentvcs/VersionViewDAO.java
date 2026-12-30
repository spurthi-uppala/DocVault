
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VersionViewDAO {

    public String getVersionContent(int versionId)
            throws Exception {

        String sql = """
            SELECT content
            FROM versions
            WHERE version_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, versionId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("content");
                }
            }
        }

        return "";
    }
}
