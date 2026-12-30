
package com.documentvcs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class EditDocumentFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color ACCENT = new Color(167, 139, 250);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color BORDER = new Color(220, 210, 240);

    public EditDocumentFrame(int documentId, String username) {

        setTitle("DocVault | Edit Document");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        // Main panel
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BACKGROUND);
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(
            headerPanel, BoxLayout.Y_AXIS
        ));
        headerPanel.setBackground(BACKGROUND);

        JLabel heading = new JLabel("Edit Document");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "Make your changes and save them as a new version."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Editor card
        JPanel editorCard = new JPanel(new GridBagLayout());
        editorCard.setBackground(Color.WHITE);
        editorCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        // Version comment
        JLabel commentLabel = new JLabel("Version Comment");
        commentLabel.setFont(new Font("Arial", Font.BOLD, 14));
        commentLabel.setForeground(TEXT);

        JTextField comment = new JTextField();
        comment.setFont(new Font("Arial", Font.PLAIN, 15));
        comment.setForeground(TEXT);
        comment.setPreferredSize(new Dimension(500, 40));
        comment.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        gbc.gridy = 0;
        editorCard.add(commentLabel, gbc);

        gbc.gridy = 1;
        editorCard.add(comment, gbc);

        // Document content
        JLabel contentLabel = new JLabel("Document Content");
        contentLabel.setFont(new Font("Arial", Font.BOLD, 14));
        contentLabel.setForeground(TEXT);

        JTextArea content = new JTextArea();
        content.setFont(new Font("Arial", Font.PLAIN, 15));
        content.setForeground(TEXT);
        content.setLineWrap(true);
        content.setWrapStyleWord(true);
        content.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(BORDER, 1)
        );

        gbc.gridy = 2;
        editorCard.add(contentLabel, gbc);

        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        editorCard.add(scrollPane, gbc);

        // Load existing content
        try {
            DocumentViewDAO dao = new DocumentViewDAO();
            content.setText(dao.getDocumentContent(documentId));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error loading document: " + ex.getMessage());
        }

        // Buttons
        JButton saveButton = new JButton("Save as New Version");
        saveButton.setPreferredSize(new Dimension(210, 43));
        saveButton.setBackground(PRIMARY);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.setFocusPainted(false);
        saveButton.setBorderPainted(false);

        JButton closeButton = new JButton("Close");
        closeButton.setPreferredSize(new Dimension(130, 43));
        closeButton.setBackground(new Color(241, 235, 255));
        closeButton.setForeground(PRIMARY);
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BACKGROUND);
        bottomPanel.add(saveButton);
        bottomPanel.add(closeButton);

        // Save as new version functionality
        saveButton.addActionListener(e -> {

            String text = content.getText().trim();
            String note = comment.getText().trim();

            if (text.isEmpty() || note.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter content and version comment.");
                return;
            }

            try {
                VersionDAO dao = new VersionDAO();

                boolean success = dao.saveNewVersion(
                    documentId, text, note
                );

                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "New version saved successfully!");
                    dispose();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error saving version: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Close functionality
        closeButton.addActionListener(e -> dispose());

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(editorCard, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }
}
