
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DocumentViewDAO {

    public String getDocumentContent(int documentId) throws Exception {

        String sql = """
            SELECT content
            FROM versions
            WHERE document_id = ?
            ORDER BY version_number DESC
            LIMIT 1
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, documentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("content");
                }
            }
        }

        return "";
    }
}
