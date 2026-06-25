package ui;

import dao.AttemptDAO;
import model.UserReport;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminAnalyticsFrame extends JFrame {

public AdminAnalyticsFrame() {

    setTitle("Admin Analytics Report");
    setSize(900, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new BorderLayout(10,10));

    getContentPane().setBackground(new Color(255,252,245));

    // ========= TITLE =========
    JLabel titleLabel =
            new JLabel("ADMIN ANALYTICS DASHBOARD");

    titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
    titleLabel.setForeground(new Color(0,96,100));
    titleLabel.setBorder(
            BorderFactory.createEmptyBorder(15,10,15,10));

    add(titleLabel, BorderLayout.NORTH);

    String[] columns = {
            "Username",
            "Attempts",
            "Avg %",
            "Best %",
            "Last Attempt (IST)"
    };

    DefaultTableModel model =
            new DefaultTableModel(columns,0);

    JTable table = new JTable(model);

    // ========= TABLE STYLE =========
    table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    table.setRowHeight(30);
    table.setBackground(Color.WHITE);
    table.setGridColor(new Color(230,230,230));

    table.setSelectionBackground(
            new Color(255,167,38));

    table.setSelectionForeground(Color.BLACK);

    // Header Style
    table.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 14));

    table.getTableHeader().setBackground(
            new Color(0,121,107));

    table.getTableHeader().setForeground(Color.WHITE);

    table.getTableHeader().setPreferredSize(
            new Dimension(100,35));

    // Center alignment
    DefaultTableCellRenderer centerRenderer =
            new DefaultTableCellRenderer();

    centerRenderer.setHorizontalAlignment(
            SwingConstants.CENTER);

    for(int i=0;i<table.getColumnCount();i++) {

        table.getColumnModel()
                .getColumn(i)
                .setCellRenderer(centerRenderer);
    }

    AttemptDAO dao = new AttemptDAO();

    List<UserReport> list =
            dao.getUserAnalyticsReport();

    if(list.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "No quiz attempts found."
        );

    } else {

        for(UserReport r : list) {

            model.addRow(new Object[]{

                    r.getUsername(),

                    r.getTotalAttempts(),

                    String.format("%.2f",
                            r.getAvgPercentage()),

                    String.format("%.2f",
                            r.getBestPercentage()),

                    convertToIST(
                            r.getLastAttempt())
            });
        }
    }

    JScrollPane scrollPane =
            new JScrollPane(table);

    scrollPane.setBorder(
            BorderFactory.createCompoundBorder(

                    BorderFactory.createLineBorder(
                            new Color(255,183,77),2),

                    BorderFactory.createEmptyBorder(
                            10,20,20,20)
            ));

    add(scrollPane, BorderLayout.CENTER);
}

// =========================
// FIX TIME TO INDIA (IST)
// =========================
private String convertToIST(String dbTime) {

    try {

        if(dbTime == null)
            return "N/A";

        java.time.LocalDateTime dateTime =
                java.time.LocalDateTime.parse(
                        dbTime.replace(" ","T")
                );

        java.time.ZoneId utcZone =
                java.time.ZoneId.of("UTC");

        java.time.ZoneId istZone =
                java.time.ZoneId.of("Asia/Kolkata");

        java.time.ZonedDateTime utcZoned =
                dateTime.atZone(utcZone);

        java.time.ZonedDateTime istTime =
                utcZoned.withZoneSameInstant(
                        istZone);

        return istTime.toString()
                .replace("T"," ");

    }
    catch(Exception e) {

        return dbTime;
    }
}


}
