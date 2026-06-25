package ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient Panel
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0,
                        new Color(52, 73, 94),
                        getWidth(), getHeight(),
                        new Color(44, 62, 80));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("ADMIN DASHBOARD", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        panel.add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(6,1,15,15));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(20,60,20,60));

        JButton createQuizBtn = new JButton("📝 Create Quiz");
        JButton addQuestionBtn = new JButton("➕ Add Questions");
        JButton viewQuizBtn = new JButton("📚 View Quizzes");
        JButton viewQuestionBtn = new JButton("📄 View Questions");
        JButton analyticsBtn = new JButton("📈 Analytics Dashboard");
        JButton logoutBtn = new JButton("🚪 Logout");

        // Different colors
        styleButton(createQuizBtn, new Color(52,152,219));
        styleButton(addQuestionBtn, new Color(46,204,113));
        styleButton(viewQuizBtn, new Color(155,89,182));
        styleButton(viewQuestionBtn, new Color(241,196,15));
        styleButton(analyticsBtn, new Color(230,126,34));
        styleButton(logoutBtn, new Color(231,76,60));

        buttonPanel.add(createQuizBtn);
        buttonPanel.add(addQuestionBtn);
        buttonPanel.add(viewQuizBtn);
        buttonPanel.add(viewQuestionBtn);
        buttonPanel.add(analyticsBtn);
        buttonPanel.add(logoutBtn);

        panel.add(buttonPanel, BorderLayout.CENTER);

        add(panel);

        // ================= ACTIONS (UNCHANGED) =================

        createQuizBtn.addActionListener(e ->
                new CreateQuizFrame().setVisible(true));

        addQuestionBtn.addActionListener(e ->
                new AddQuestionFrame().setVisible(true));

        viewQuizBtn.addActionListener(e ->
                new ViewQuizFrame().setVisible(true));

        viewQuestionBtn.addActionListener(e -> {

            String input = JOptionPane.showInputDialog(
                    this,
                    "Enter Quiz ID:"
            );

            if (input == null || input.trim().isEmpty()) {
                return;
            }

            try {

                int quizId = Integer.parseInt(input.trim());

                new ViewQuestionFrame(quizId).setVisible(true);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Quiz ID"
                );
            }
        });

        analyticsBtn.addActionListener(e -> {
            new AdminAnalyticsFrame().setVisible(true);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    // Button Style
    private void styleButton(JButton btn, Color color) {

        btn.setBackground(color);
        btn.setForeground(Color.WHITE);

        btn.setFont(new Font("Arial", Font.BOLD, 16));

        btn.setFocusPainted(false);

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setPreferredSize(new Dimension(200, 50));
    }
}