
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

public class ActivityLogFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);

    public ActivityLogFrame(int userId) {

        setTitle("DocVault - Activity Log");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 25, 35)
        );

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("Activity History");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "Track all your document activities in one place"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(120, 110, 140));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new javax.swing.BoxLayout(
            titlePanel, javax.swing.BoxLayout.Y_AXIS
        ));
        titlePanel.setBackground(BACKGROUND);

        titlePanel.add(heading);
        titlePanel.add(javax.swing.Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        // Table
        String[] columns = {
            "Document Name", "Action", "Date & Time"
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
        table.setSelectionBackground(new Color(230, 220, 250));
        table.setSelectionForeground(PRIMARY);
        table.setGridColor(new Color(235, 230, 245));
        table.setShowVerticalLines(false);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setPreferredSize(new Dimension(0, 42));
        tableHeader.setBackground(PRIMARY);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setReorderingAllowed(false);

        try {
            ActivityDAO dao = new ActivityDAO();

            List<String[]> activities = dao.getActivities(userId);

            for (String[] activity : activities) {
                model.addRow(activity);
            }

            if (activities.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "No activities found!"
                );
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error loading activities: " + ex.getMessage()
            );
            ex.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(230, 220, 250), 1
            )
        );
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(230, 220, 250), 1
                ),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
            )
        );
        tableCard.add(scrollPane, BorderLayout.CENTER);

        // Close button
        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setForeground(Color.WHITE);
        closeButton.setBackground(PRIMARY);
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setPreferredSize(new Dimension(130, 42));
        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BACKGROUND);
        bottomPanel.add(closeButton);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tableCard, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}
