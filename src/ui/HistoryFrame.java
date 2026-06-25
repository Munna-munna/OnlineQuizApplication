package ui;

import dao.AttemptDAO;
import model.Attempt;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HistoryFrame extends JFrame {

    public HistoryFrame(User user) {

        setTitle("Quiz History");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        AttemptDAO dao = new AttemptDAO();

        List<Attempt> attempts =
                dao.getAttemptsByUser(user.getUserId());

        if (attempts.isEmpty()) {

            area.setText("No quiz attempts found.");

        } else {

            StringBuilder sb = new StringBuilder();

            for (Attempt a : attempts) {

                sb.append("Quiz ID: ")
                  .append(a.getQuizId())
                  .append("\n");

                sb.append("Score: ")
                  .append(a.getScore())
                  .append("/")
                  .append(a.getTotalQuestions())
                  .append("\n");

                sb.append("Percentage: ")
                  .append(String.format("%.2f", a.getPercentage()))
                  .append("%\n");

                sb.append("Date: ")
                  .append(a.getAttemptDate())
                  .append("\n");

                sb.append("----------------------------------\n");
            }

            area.setText(sb.toString());
        }

        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}