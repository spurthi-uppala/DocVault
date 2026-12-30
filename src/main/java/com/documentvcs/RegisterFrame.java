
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

public class RegisterFrame extends JFrame {

    private final Color PRIMARY = new Color(73, 52, 119);
    private final Color ACCENT = new Color(167, 139, 250);
    private final Color BACKGROUND = new Color(249, 247, 255);
    private final Color TEXT = new Color(55, 45, 75);
    private final Color BORDER = new Color(220, 210, 240);

    public RegisterFrame() {

        setTitle("DocVault | Create Account");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(420, 570));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(25, 40, 25, 40)
        ));

        // Logo
        JLabel logo = new JLabel("✦ DocVault");
        logo.setFont(new Font("Arial", Font.BOLD, 17));
        logo.setForeground(ACCENT);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Heading
        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Join Document Version Control System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username
        JLabel userLabel = createLabel("Username");
        JTextField username = createField();

        // Email
        JLabel emailLabel = createLabel("Email");
        JTextField email = createField();

        // Password
        JLabel passLabel = createLabel("Password");
        JPasswordField password = createPasswordField();

        // Confirm Password
        JLabel confirmLabel = createLabel("Confirm Password");
        JPasswordField confirmPassword = createPasswordField();

        // Register button
        JButton registerButton = new JButton("Create Account");
        registerButton.setMaximumSize(new Dimension(320, 42));
        registerButton.setBackground(PRIMARY);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 15));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Login button
        JButton loginButton = new JButton("Already have an account? Login");
        loginButton.setMaximumSize(new Dimension(320, 38));
        loginButton.setBackground(Color.WHITE);
        loginButton.setForeground(PRIMARY);
        loginButton.setFont(new Font("Arial", Font.BOLD, 13));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components
        card.add(logo);
        card.add(Box.createVerticalStrut(10));
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(22));

        card.add(userLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(username);
        card.add(Box.createVerticalStrut(12));

        card.add(emailLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(email);
        card.add(Box.createVerticalStrut(12));

        card.add(passLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(password);
        card.add(Box.createVerticalStrut(12));

        card.add(confirmLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(confirmPassword);
        card.add(Box.createVerticalStrut(22));

        card.add(registerButton);
        card.add(Box.createVerticalStrut(10));
        card.add(loginButton);

        mainPanel.add(card);
        add(mainPanel);

        // Registration functionality
        registerButton.addActionListener(e -> {

            String user = username.getText().trim();
            String mail = email.getText().trim();

            String pass = new String(password.getPassword());
            String confirm = new String(confirmPassword.getPassword());

            if (user.isEmpty() || mail.isEmpty() ||
                pass.isEmpty() || confirm.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            if (!mail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a valid email!");
                return;
            }

            if (pass.length() < 8) {
                JOptionPane.showMessageDialog(this,
                    "Password must contain at least 8 characters!");
                return;
            }

            if (!pass.equals(confirm)) {
                JOptionPane.showMessageDialog(this,
                    "Passwords do not match!");
                return;
            }

            try {
                UserDAO dao = new UserDAO();

                boolean success = dao.registerUser(user, mail, pass);

                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Registration successful!");

                    new LoginFrame();
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this,
                        "Email already registered!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Registration failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        loginButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setMaximumSize(new Dimension(320, 36));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setMaximumSize(new Dimension(320, 36));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegisterFrame());
    }
}
