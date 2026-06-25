package ui;

import javax.swing.*;
import java.awt.*;

public class LoginChoiceFrame extends JFrame {

    public LoginChoiceFrame() {

        setTitle("Select Login Type");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient Panel
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0,
                        new Color(52, 152, 219),
                        getWidth(), getHeight(),
                        new Color(155, 89, 182));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel(
                "ONLINE QUIZ MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);

        panel.add(titleLabel, BorderLayout.NORTH);

        // Center Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(2, 1, 20, 20));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 70, 40, 70));

        JButton adminBtn = new JButton("🔐 Admin Login");
        JButton userBtn = new JButton("👤 User Login");

        styleButton(adminBtn);
        styleButton(userBtn);

        buttonPanel.add(adminBtn);
        buttonPanel.add(userBtn);

        panel.add(buttonPanel, BorderLayout.CENTER);

        add(panel);

        // =======================
        // SAME LOGIC
        // =======================

        adminBtn.addActionListener(e -> {
            dispose();
            new AdminLoginFrame().setVisible(true);
        });

        userBtn.addActionListener(e -> {
            dispose();
            new UserLoginFrame().setVisible(true);
        });
    }

    // Button styling
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 16));

        button.setBackground(Color.WHITE);

        button.setForeground(new Color(44, 62, 80));

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(52, 152, 219), 2));
    }
}