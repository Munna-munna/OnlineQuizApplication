package ui;

import model.User;
import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class UserLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private AuthService authService = new AuthService();

    public UserLoginFrame() {

        setTitle("User Login");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(4, 2, 10, 10));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(loginBtn);
        add(registerBtn);

        // LOGIN ACTION
        loginBtn.addActionListener(e -> loginUser());

        // REGISTER ACTION
        registerBtn.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
        });
    }

    private void loginUser() {

        User user = authService.login(
                usernameField.getText(),
                new String(passwordField.getPassword())
        );

        if (user != null && user.getRole().equalsIgnoreCase("USER")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful! Welcome " + user.getUsername()
            );

            dispose();
            new UserDashboard(user).setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid User Credentials"
            );
        }
    }
}