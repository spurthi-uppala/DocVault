
package com.documentvcs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class MyDocumentsFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color BORDER = new Color(230, 220, 250);

    public MyDocumentsFrame(String username) {

        setTitle("DocVault | My Documents");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BACKGROUND);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("My Documents");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "View, open and manage your saved documents."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new javax.swing.BoxLayout(
            titlePanel, javax.swing.BoxLayout.Y_AXIS
        ));
        titlePanel.setBackground(BACKGROUND);

        titlePanel.add(heading);
        titlePanel.add(javax.swing.Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        // Table
        String[] columns = {
            "Document ID", "Document Name", "Created Date"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(241, 235, 255));
        table.setSelectionForeground(PRIMARY);
        table.setGridColor(BORDER);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(PRIMARY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setPreferredSize(new Dimension(0, 42));
        tableHeader.setReorderingAllowed(false);

        // Load documents
        try {
            MyDocumentsDAO dao = new MyDocumentsDAO();
            List<String[]> documents = dao.getDocuments(username);

            for (String[] document : documents) {
                model.addRow(document);
            }

            if (documents.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No documents found!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error loading documents: " + ex.getMessage());
            ex.printStackTrace();
        }

        // Table container
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(
            BorderFactory.createLineBorder(BORDER, 1)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JButton openButton = createButton(
            "Open Document", PRIMARY, Color.WHITE
        );

        JButton closeButton = createButton(
            "Close", new Color(241, 235, 255), PRIMARY
        );

        // Open Document action
        openButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,
                    "Please select a document first.");
                return;
            }

            int documentId = Integer.parseInt(
                table.getValueAt(selectedRow, 0).toString()
            );

            new EditDocumentFrame(documentId, username);
        });

        // Close action
        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BACKGROUND);
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );

        bottomPanel.add(openButton);
        bottomPanel.add(closeButton);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }

    private JButton createButton(
        String text, Color background, Color foreground
    ) {

        JButton button = new JButton(text);

        button.setPreferredSize(new Dimension(170, 42));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );

        return button;
    }
}
