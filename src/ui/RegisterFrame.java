package ui;

import service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.security.SecureRandom;

public class RegisterFrame extends JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private AuthService authService = new AuthService();

    public RegisterFrame() {

        setTitle("User Registration");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(5, 2, 10, 10));

        usernameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Email:"));
        add(emailField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(new JLabel("Confirm Password:"));
        add(confirmPasswordField);

        add(registerBtn);
        add(backBtn);

        registerBtn.addActionListener(e -> registerUser());

        backBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    private void registerUser() {

        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String confirmPassword = new String(confirmPasswordField.getPassword()).trim();

        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required!");
            return;
        }

        // IMPORTANT FIX (this matches YOUR AuthService method)
        String result = authService.register(
                username,
                email,
                password,
                confirmPassword,
                "USER"
        );

        JOptionPane.showMessageDialog(this, result);

        if (result.equalsIgnoreCase("Registration Successful")) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }


    // simple salt generator
    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        int value = random.nextInt(999999);
        return String.valueOf(value);
    }
}