
package com.documentvcs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class DashboardFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color SOFT = new Color(241, 235, 255);
    private final Color BORDER = new Color(230, 220, 250);

    public DashboardFrame(String username) {

        setTitle("DocVault | Dashboard");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Main panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);

        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND);
        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(35, 40, 20, 40)
        );

        JLabel heading = new JLabel(
            "Welcome, " + username + "!"
        );
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "Manage your documents and track every version in one place."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new javax.swing.BoxLayout(
            titlePanel, javax.swing.BoxLayout.Y_AXIS
        ));
        titlePanel.setBackground(BACKGROUND);

        titlePanel.add(heading);
        titlePanel.add(javax.swing.Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        panel.add(headerPanel, BorderLayout.NORTH);

        // Action section
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(BACKGROUND);
        centerPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 45, 35, 45)
        );

        JLabel sectionTitle = new JLabel("Quick Actions");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 19));
        sectionTitle.setForeground(TEXT);
        sectionTitle.setBorder(
            BorderFactory.createEmptyBorder(0, 5, 18, 0)
        );

        centerPanel.add(sectionTitle, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel(
            new GridLayout(2, 3, 18, 18)
        );
        buttonPanel.setBackground(BACKGROUND);
        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 0, 5, 0)
        );

        JButton createButton = createButton(
            "＋  Create New Document", PRIMARY, Color.WHITE
        );

        JButton documentsButton = createButton(
            "▤  My Documents", Color.WHITE, PRIMARY
        );

        JButton historyButton = createButton(
            "◷  Version History", Color.WHITE, PRIMARY
        );

        JButton activityButton = createButton(
            "▣  Activity Log", Color.WHITE, PRIMARY
        );

        JButton logoutButton = createButton(
            "↪  Logout", SOFT, PRIMARY
        );

        // Create Document action
        createButton.addActionListener(e -> {
            new DocumentFrame(username);
        });

        // My Documents action
        documentsButton.addActionListener(e -> {
            new MyDocumentsFrame(username);
        });

        // Version History action
        historyButton.addActionListener(e -> {

            try {
                MyDocumentsDAO dao = new MyDocumentsDAO();

                List<String[]> documents =
                    dao.getDocuments(username);

                if (documents.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "No documents available!");
                    return;
                }

                String[] options = new String[documents.size()];

                for (int i = 0; i < documents.size(); i++) {

                    String[] doc = documents.get(i);

                    options[i] = doc[0] + " - " + doc[1];
                }

                String selected = (String) JOptionPane.showInputDialog(
                    this,
                    "Select a document to view its version history:",
                    "Version History",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
                );

                if (selected != null) {

                    int selectedIndex = -1;

                    for (int i = 0; i < options.length; i++) {

                        if (options[i].equals(selected)) {
                            selectedIndex = i;
                            break;
                        }
                    }

                    if (selectedIndex != -1) {

                        int documentId = Integer.parseInt(
                            documents.get(selectedIndex)[0]
                        );

                        new VersionHistoryFrame(documentId);
                    }
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                    "Error opening Version History: "
                    + ex.getMessage());

                ex.printStackTrace();
            }
        });

        // Activity Log action
        activityButton.addActionListener(e -> {

            try {
                UserDAO dao = new UserDAO();

                int userId = dao.getUserId(username);

                if (userId != -1) {
                    new ActivityLogFrame(userId);
                } else {
                    JOptionPane.showMessageDialog(this,
                        "User not found!");
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                    "Error opening Activity Log: " + ex.getMessage());
            }
        });

        // Logout action
        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        // Add buttons
        buttonPanel.add(createButton);
        buttonPanel.add(documentsButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(activityButton);
        buttonPanel.add(logoutButton);

        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    // Common button styling
    private JButton createButton(
        String text, Color background, Color foreground
    ) {

        JButton button = new JButton(text);

        button.setPreferredSize(new Dimension(220, 100));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Arial", Font.BOLD, 15));

        button.setFocusPainted(false);
        button.setBorderPainted(true);

        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
            )
        );

        return button;
    }
}
