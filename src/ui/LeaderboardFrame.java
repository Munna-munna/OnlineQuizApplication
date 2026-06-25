package ui;

import dao.AttemptDAO;
import model.UserReport;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LeaderboardFrame extends JFrame {

    public LeaderboardFrame() {

        setTitle("Leaderboard - Top Performers");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // ================= TITLE =================
        JLabel title = new JLabel("TOP PERFORMERS LEADERBOARD", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(128, 0, 128));

        JLabel subtitle = new JLabel(
                "Highest Scores and Attempts",
                JLabel.CENTER);

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(90, 90, 90));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);

        titlePanel.add(title);
        titlePanel.add(subtitle);

        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // ================= TABLE =================
        String[] columns = {
                "Rank",
                "Username",
                "Best Score %",
                "Attempts"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.setGridColor(new Color(220, 220, 220));
        table.setBackground(Color.WHITE);

        table.setSelectionBackground(new Color(255, 204, 128));
        table.setSelectionForeground(Color.BLACK);

        // Header
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        table.getTableHeader().setBackground(
                new Color(46, 125, 50));

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40));

        // Center alignment
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 180, 180), 2));

        // ================= DATA =================
        AttemptDAO dao = new AttemptDAO();
        List<UserReport> list = dao.getLeaderboard();

        int rank = 1;

        for (UserReport r : list) {

            String rankText;

            if (rank == 1) {
                rankText = "1 (Gold)";
            }
            else if (rank == 2) {
                rankText = "2 (Silver)";
            }
            else if (rank == 3) {
                rankText = "3 (Bronze)";
            }
            else {
                rankText = String.valueOf(rank);
            }

            model.addRow(new Object[]{

                    rankText,

                    r.getUsername(),

                    String.format("%.2f", r.getBestPercentage()),

                    r.getTotalAttempts()
            });

            rank++;
        }

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // ================= FOOTER =================
        JLabel footer = new JLabel(
                "Keep Practicing And Improve Your Rank",
                JLabel.CENTER);

        footer.setFont(
                new Font("Segoe UI", Font.ITALIC, 13));

        footer.setForeground(
                new Color(100, 100, 100));

        footer.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
    }
}