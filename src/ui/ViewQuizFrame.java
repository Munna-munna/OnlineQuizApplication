package ui;

import dao.QuizDAO;
import model.Quiz;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewQuizFrame extends JFrame {

    private JTextArea area;
    private QuizDAO dao;

    public ViewQuizFrame() {

        dao = new QuizDAO();

        setTitle("View Quizzes");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setEditable(false);

        JButton editBtn = new JButton("Edit Quiz");
        JButton deleteBtn = new JButton("Delete Quiz");

        JPanel panel = new JPanel();

        panel.add(editBtn);
        panel.add(deleteBtn);

        add(new JScrollPane(area), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        editBtn.addActionListener(e -> editQuiz());
        deleteBtn.addActionListener(e -> deleteQuiz());

        loadQuizzes();
    }

    // LOAD QUIZZES
    private void loadQuizzes() {

        List<Quiz> quizzes = dao.getAllQuizzes();

        StringBuilder sb = new StringBuilder();

        for (Quiz q : quizzes) {

            sb.append("Quiz ID: ")
                    .append(q.getQuizId())
                    .append("\n");

            sb.append("Title: ")
                    .append(q.getTitle())
                    .append("\n");

            sb.append("Topic: ")
                    .append(q.getTopic())
                    .append("\n");

            sb.append("Difficulty: ")
                    .append(q.getDifficulty())
                    .append("\n");

            sb.append("------------------------------------\n");
        }

        area.setText(sb.toString());
    }

    // DELETE QUIZ
    private void deleteQuiz() {

        String input =
                JOptionPane.showInputDialog(this,
                        "Enter Quiz ID:");

        if (input == null)
            return;

        int id = Integer.parseInt(input);

        if (dao.deleteQuiz(id)) {

            JOptionPane.showMessageDialog(this,
                    "Quiz deleted.");

            loadQuizzes();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Quiz not found.");
        }
    }

    // EDIT QUIZ
    private void editQuiz() {

        String input =
                JOptionPane.showInputDialog(this,
                        "Enter Quiz ID:");

        if (input == null)
            return;

        int id = Integer.parseInt(input);

        Quiz q = dao.getQuizById(id);

        if (q == null) {

            JOptionPane.showMessageDialog(this,
                    "Quiz not found.");

            return;
        }

        String title =
                JOptionPane.showInputDialog(
                        this,
                        "New Title:",
                        q.getTitle());

        String topic =
                JOptionPane.showInputDialog(
                        this,
                        "New Topic:",
                        q.getTopic());

        String difficulty =
                JOptionPane.showInputDialog(
                        this,
                        "New Difficulty:",
                        q.getDifficulty());

        q.setTitle(title);
        q.setTopic(topic);
        q.setDifficulty(difficulty);

        if (dao.updateQuiz(q)) {

            JOptionPane.showMessageDialog(this,
                    "Quiz updated successfully.");

            loadQuizzes();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Update failed.");
        }
    }
}