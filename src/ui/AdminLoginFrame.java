package ui;

import model.User;
import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class AdminLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private AuthService authService = new AuthService();

    public AdminLoginFrame() {

        setTitle("Admin Login");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 10, 10));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(loginBtn);

        loginBtn.addActionListener(e -> login());
    }

    private void login() {

        User user = authService.login(
                usernameField.getText(),
                new String(passwordField.getPassword())
        );

        if (user != null && user.getRole().equalsIgnoreCase("ADMIN")) {

            JOptionPane.showMessageDialog(this, "Admin Login Success");

            dispose();
            new AdminDashboard().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
        }
    }
}
