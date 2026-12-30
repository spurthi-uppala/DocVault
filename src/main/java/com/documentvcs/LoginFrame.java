
package com.documentvcs;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class LoginFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color ACCENT = new Color(167, 139, 250);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);

    public LoginFrame() {

        setTitle("DocVault | Login");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Main background
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND);

        // Login card
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(410, 440));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(230, 220, 250), 1),
            BorderFactory.createEmptyBorder(35, 40, 35, 40)
        ));

        // Application name
        JLabel logo = new JLabel("✦ DocVault");
        logo.setFont(new Font("Arial", Font.BOLD, 18));
        logo.setForeground(ACCENT);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Heading
        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your DVCS account");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(130, 120, 145));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 13));
        userLabel.setForeground(TEXT);
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField username = new JTextField();
        username.setMaximumSize(new Dimension(330, 40));
        username.setFont(new Font("Arial", Font.PLAIN, 14));
        username.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(220, 210, 240)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 13));
        passLabel.setForeground(TEXT);
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField password = new JPasswordField();
        password.setMaximumSize(new Dimension(330, 40));
        password.setFont(new Font("Arial", Font.PLAIN, 14));
        password.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(220, 210, 240)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(330, 43));
        loginButton.setBackground(PRIMARY);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setCursor(
            new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        // Register button
        JButton registerButton =
            new JButton("Create New Account");

        registerButton.setMaximumSize(new Dimension(330, 40));
        registerButton.setBackground(new Color(241, 235, 255));
        registerButton.setForeground(PRIMARY);
        registerButton.setFont(new Font("Arial", Font.BOLD, 13));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components
        card.add(logo);
        card.add(Box.createVerticalStrut(15));

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(30));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(username);
        card.add(Box.createVerticalStrut(20));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(password);
        card.add(Box.createVerticalStrut(28));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(13));
        card.add(registerButton);

        mainPanel.add(card);
        add(mainPanel);

        // Login functionality
        loginButton.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter username and password!");
                return;
            }

            try {
                AuthService auth = new AuthService();

                boolean success = auth.login(user, pass);

                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Login Successful! Welcome " + user);

                    new DashboardFrame(user);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this,
                        "Invalid username or password!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Login failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Registration navigation
        registerButton.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
