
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

public class DocumentFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color ACCENT = new Color(167, 139, 250);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color BORDER = new Color(220, 210, 240);

    public DocumentFrame(String username) {

        setTitle("DocVault | Create Document");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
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

        JLabel heading = new JLabel("Create New Document");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(PRIMARY);

        JLabel subtitle = new JLabel(
            "Write your content and save your first document version."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Form card
        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(8, 0, 8, 0);

        // Document name
        JLabel nameLabel = createLabel("Document Name");

        JTextField documentName = createField();
        documentName.setPreferredSize(new Dimension(500, 40));

        gbc.gridy = 0;
        formCard.add(nameLabel, gbc);

        gbc.gridy = 1;
        formCard.add(documentName, gbc);

        // Document content
        JLabel contentLabel = createLabel("Document Content");

        JTextArea content = new JTextArea();
        content.setFont(new Font("Arial", Font.PLAIN, 15));
        content.setForeground(TEXT);
        content.setLineWrap(true);
        content.setWrapStyleWord(true);
        content.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JScrollPane contentScroll = new JScrollPane(content);
        contentScroll.setBorder(
            BorderFactory.createLineBorder(BORDER, 1)
        );

        gbc.gridy = 2;
        formCard.add(contentLabel, gbc);

        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        formCard.add(contentScroll, gbc);

        // Version comment
        JLabel commentLabel = createLabel("Version Comment");

        JTextField comment = createField();
        comment.setPreferredSize(new Dimension(500, 40));

        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;
        formCard.add(commentLabel, gbc);

        gbc.gridy = 5;
        formCard.add(comment, gbc);

        // Buttons
        JButton saveButton = createButton(
            "Save Document", PRIMARY, Color.WHITE
        );

        JButton backButton = createButton(
            "Back", new Color(241, 235, 255), PRIMARY
        );

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BACKGROUND);
        bottomPanel.add(saveButton);
        bottomPanel.add(backButton);

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(formCard, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        // Save Document functionality
        saveButton.addActionListener(e -> {

            String name = documentName.getText().trim();
            String text = content.getText().trim();
            String note = comment.getText().trim();

            if (name.isEmpty() || text.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter document name and content!");
                return;
            }

            try {
                DocumentDAO dao = new DocumentDAO();

                boolean success = dao.saveDocument(
                    username, name, text, note
                );

                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Document saved successfully!");

                    dispose();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error saving document: " + ex.getMessage());

                ex.printStackTrace();
            }
        });

        // Back functionality
        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT);
        return label;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }

    private JButton createButton(
        String text, Color background, Color foreground
    ) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(165, 42));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        return button;
    }
}
