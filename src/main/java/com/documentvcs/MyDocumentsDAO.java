
package com.documentvcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MyDocumentsDAO {

    public List<String[]> getDocuments(String username) throws Exception {

        List<String[]> documents = new ArrayList<>();

        String sql = """
            SELECT d.document_id, d.document_name, d.created_at
            FROM documents d
            JOIN users u ON d.user_id = u.user_id
            WHERE u.username = ?
            ORDER BY d.created_at DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String[] document = {
                        rs.getString("document_id"),
                        rs.getString("document_name"),
                        rs.getString("created_at")
                    };

                    documents.add(document);
                }
            }
        }

        return documents;
    }
}
