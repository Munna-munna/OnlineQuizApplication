package ui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JFrame {

    private User user;

    public UserDashboard(User user) {

        this.user = user;

        setTitle("User Dashboard - " + user.getUsername());
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient Background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0,
                        new Color(20, 30, 48),
                        getWidth(), getHeight(),
                        new Color(36, 59, 85));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        mainPanel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel(
                "WELCOME " + user.getUsername().toUpperCase(),
                SwingConstants.CENTER);

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        mainPanel.add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(4,1,20,20));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(20,70,30,70));

        JButton leaderboardBtn = new JButton("🏆 Leaderboard");
        JButton takeQuizBtn = new JButton("📝 Take Quiz");
        JButton viewHistoryBtn = new JButton("📊 View History");
        JButton logoutBtn = new JButton("🚪 Logout");

        // Different colors for every button
        styleButton(leaderboardBtn, new Color(155, 89, 182)); // Purple
        styleButton(takeQuizBtn, new Color(52, 152, 219)); // Blue
        styleButton(viewHistoryBtn, new Color(46, 204, 113)); // Green
        styleButton(logoutBtn, new Color(231, 76, 60)); // Red

        buttonPanel.add(leaderboardBtn);
        buttonPanel.add(takeQuizBtn);
        buttonPanel.add(viewHistoryBtn);
        buttonPanel.add(logoutBtn);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);

        // =====================
        // TAKE QUIZ
        // =====================
        takeQuizBtn.addActionListener(e -> {
            new TakeQuizFrame(user).setVisible(true);
        });

        // =====================
        // VIEW HISTORY
        // =====================
        viewHistoryBtn.addActionListener(e -> {
            new HistoryFrame(user).setVisible(true);
        });

        // =====================
        // LOGOUT
        // =====================
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        // =====================
        // LEADERBOARD
        // =====================
        leaderboardBtn.addActionListener(e -> {
            new LeaderboardFrame().setVisible(true);
        });
    }

    // Button Style
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(new Font("Arial", Font.BOLD, 16));

        button.setFocusPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(220, 55));
    }
}