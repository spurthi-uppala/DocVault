
package com.documentvcs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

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
import javax.swing.SwingConstants;

public class VersionHistoryFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color BORDER = new Color(230, 220, 250);
    private final Color SOFT = new Color(241, 235, 255);

    private int documentId;
    private JPanel timelinePanel;

    public VersionHistoryFrame(int documentId) {

        this.documentId = documentId;

        setTitle("DocVault | Version Timeline");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 25, 35)
        );

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BACKGROUND);

        JLabel title = new JLabel("Version Timeline");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "Explore changes and restore previous versions of your document."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        // Timeline panel
        timelinePanel = new JPanel();
        timelinePanel.setLayout(
            new BoxLayout(timelinePanel, BoxLayout.Y_AXIS)
        );
        timelinePanel.setBackground(BACKGROUND);
        timelinePanel.setBorder(
            BorderFactory.createEmptyBorder(10, 5, 15, 5)
        );

        loadVersions();

        JScrollPane scrollPane = new JScrollPane(timelinePanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        // Close button
        JButton closeButton = createButton(
            "Close", SOFT, PRIMARY
        );

        closeButton.addActionListener(e -> dispose());

        JPanel bottom = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );
        bottom.setBackground(BACKGROUND);
        bottom.add(closeButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottom, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // Load versions from database
    private void loadVersions() {

        try {
            VersionHistoryDAO dao = new VersionHistoryDAO();

            List<String[]> versions =
                dao.getVersionHistory(documentId);

            if (versions.isEmpty()) {

                JLabel emptyLabel = new JLabel(
                    "No version history found.",
                    SwingConstants.CENTER
                );

                emptyLabel.setFont(
                    new Font("Arial", Font.PLAIN, 16)
                );
                emptyLabel.setForeground(TEXT);

                timelinePanel.add(emptyLabel);
                return;
            }

            for (int i = 0; i < versions.size(); i++) {

                addVersionCard(versions.get(i), i == 0);

                timelinePanel.add(Box.createVerticalStrut(15));
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error loading version history: " + ex.getMessage());

            ex.printStackTrace();
        }
    }

    // Create individual version card
    private void addVersionCard(
        String[] version, boolean latest
    ) {

        int versionId = Integer.parseInt(version[0]);
        String versionNumber = version[1];
        String comment = version[2];
        String date = version[3];

        // Card
        JPanel card = new JPanel(new BorderLayout(15, 10));
        card.setBackground(Color.WHITE);

        card.setPreferredSize(new Dimension(800, 165));
        card.setMinimumSize(new Dimension(700, 165));
        card.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 165)
        );

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    latest ? PRIMARY : BORDER,
                    latest ? 2 : 1
                ),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)
            )
        );

        // Version details
        JPanel details = new JPanel();
        details.setLayout(
            new BoxLayout(details, BoxLayout.Y_AXIS)
        );
        details.setBackground(Color.WHITE);

        JLabel versionLabel = new JLabel(
            "Version " + versionNumber
        );
        versionLabel.setFont(
            new Font("Arial", Font.BOLD, 21)
        );
        versionLabel.setForeground(PRIMARY);
        versionLabel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel commentLabel = new JLabel(
            "Comment: " +
            (comment == null || comment.isBlank()
                ? "No comment" : comment)
        );
        commentLabel.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );
        commentLabel.setForeground(TEXT);
        commentLabel.setAlignmentX(LEFT_ALIGNMENT);

        JLabel dateLabel = new JLabel(
            "Created: " + date
        );
        dateLabel.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );
        dateLabel.setForeground(Color.GRAY);
        dateLabel.setAlignmentX(LEFT_ALIGNMENT);

        JPanel titleRow = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 0)
        );
        titleRow.setBackground(Color.WHITE);
        titleRow.setAlignmentX(LEFT_ALIGNMENT);

        titleRow.add(versionLabel);

        if (latest) {

            JLabel latestLabel = new JLabel("LATEST");
            latestLabel.setFont(
                new Font("Arial", Font.BOLD, 10)
            );
            latestLabel.setForeground(Color.WHITE);
            latestLabel.setOpaque(true);
            latestLabel.setBackground(PRIMARY);
            latestLabel.setBorder(
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
            );

            titleRow.add(latestLabel);
        }

        details.add(titleRow);
        details.add(Box.createVerticalStrut(12));
        details.add(commentLabel);
        details.add(Box.createVerticalStrut(9));
        details.add(dateLabel);

        // Action buttons
        JButton viewButton = createButton(
            "View Version", PRIMARY, Color.WHITE
        );

        JButton restoreButton = createButton(
            "Restore Version", SOFT, PRIMARY
        );

        viewButton.addActionListener(e ->
            viewVersion(versionId)
        );

        restoreButton.addActionListener(e ->
            restoreVersion(versionId, versionNumber)
        );

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 8, 5)
        );
        actions.setBackground(Color.WHITE);
        actions.add(viewButton);
        actions.add(restoreButton);

        card.add(details, BorderLayout.CENTER);
        card.add(actions, BorderLayout.SOUTH);

        timelinePanel.add(card);
    }

    // View selected version
    private void viewVersion(int versionId) {

        try {
            VersionViewDAO dao = new VersionViewDAO();

            String content = dao.getVersionContent(versionId);

            JTextArea textArea = new JTextArea(content);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setEditable(false);
            textArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
            );
            textArea.setForeground(TEXT);
            textArea.setBackground(Color.WHITE);
            textArea.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
            );

            JScrollPane contentScroll = new JScrollPane(textArea);
            contentScroll.setPreferredSize(
                new Dimension(550, 350)
            );
            contentScroll.setBorder(
                BorderFactory.createLineBorder(BORDER)
            );

            JOptionPane.showMessageDialog(
                this,
                contentScroll,
                "Version Content",
                JOptionPane.PLAIN_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error viewing version: " + ex.getMessage());
        }
    }

    // Restore selected version
    private void restoreVersion(
        int versionId, String versionNumber
    ) {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Restore Version " + versionNumber + "?",
            "Confirm Restore",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            VersionViewDAO viewDAO = new VersionViewDAO();

            String content = viewDAO.getVersionContent(versionId);

            VersionDAO versionDAO = new VersionDAO();

            boolean success = versionDAO.saveNewVersion(
                documentId,
                content,
                "Restored from Version " + versionNumber
            );

            if (success) {

                JOptionPane.showMessageDialog(this,
                    "Version restored successfully!");

                dispose();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                "Error restoring version: " + ex.getMessage());

            ex.printStackTrace();
        }
    }

    // Button styling
    private JButton createButton(
        String text, Color background, Color foreground
    ) {

        JButton button = new JButton(text);

        button.setPreferredSize(new Dimension(175, 42));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        return button;
    }
}
