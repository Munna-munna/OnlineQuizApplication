package ui;

import model.User;
import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private AuthService authService = new AuthService();

    public LoginFrame() {

        setTitle("Quiz Application - Login");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(320, 200));
        card.setLayout(new GridLayout(5, 1, 10, 10));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(31, 58, 147));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        styleButton(loginBtn);
        styleButton(registerBtn);

        loginBtn.addActionListener(e -> loginUser());

        registerBtn.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
        });

        card.add(title);
        card.add(usernameField);
        card.add(passwordField);
        card.add(loginBtn);
        card.add(registerBtn);

        mainPanel.add(card);

        add(mainPanel);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(47, 128, 237));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
    }

    private void loginUser() {

        User user = authService.login(
                usernameField.getText(),
                new String(passwordField.getPassword())
        );

        if (user != null) {

            JOptionPane.showMessageDialog(this,
                    "Welcome " + user.getUsername());

            dispose();

            if (user.getRole().equalsIgnoreCase("ADMIN")) {
                new AdminDashboard().setVisible(true);
            } else {
                new UserDashboard(user).setVisible(true);
            }

        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Credentials");
        }
    }
}