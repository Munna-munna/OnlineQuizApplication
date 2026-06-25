package ui;

import dao.AttemptDAO;
import model.Attempt;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewHistoryFrame extends JFrame {

    public ViewHistoryFrame(User user) {

        setTitle("Quiz History - " + user.getUsername());
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(245, 247, 250));

        // ================= TITLE =================
        JLabel title = new JLabel("📊 QUIZ ATTEMPT HISTORY", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(31, 58, 147));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(title, BorderLayout.NORTH);

        // ================= TABLE =================
        String[] columns = {
                "Quiz ID",
                "Score",
                "Total Questions",
                "Percentage",
                "Date"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        // Table styling
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.setGridColor(new Color(220, 220, 220));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(47, 128, 237));
        table.setSelectionForeground(Color.WHITE);

        // Header styling
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(47, 128, 237));
        table.getTableHeader().setForeground(Color.WHITE);

        // Center alignment
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // ================= DATA LOAD (NO CHANGE) =================
        AttemptDAO dao = new AttemptDAO();
        List<Attempt> list = dao.getAttemptsByUser(user.getUserId());

        for (Attempt a : list) {

            Object[] row = {
                    a.getQuizId(),
                    a.getScore(),
                    a.getTotalQuestions(),
                    String.format("%.2f%%", a.getPercentage()),
                    a.getAttemptDate()
            };

            model.addRow(row);
        }

        add(scrollPane, BorderLayout.CENTER);
    }
}