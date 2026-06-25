package ui;

import dao.QuizDAO;
import model.Quiz;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class TakeQuizFrame extends JFrame {

    private JComboBox<String> difficultyBox;
    private JComboBox<Quiz> quizCombo;
    private User user;

    public TakeQuizFrame(User user) {

        this.user = user;

        setTitle("Take Quiz");
        setSize(480, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 247, 250));

        setLayout(new GridLayout(4, 1, 10, 10));

        // ================= LABEL STYLE =================
        JLabel title1 = new JLabel("Select Difficulty");
        title1.setHorizontalAlignment(SwingConstants.CENTER);
        title1.setFont(new Font("Arial", Font.BOLD, 14));
        title1.setForeground(new Color(31, 58, 147));

        JLabel title2 = new JLabel("Select Quiz");
        title2.setHorizontalAlignment(SwingConstants.CENTER);
        title2.setFont(new Font("Arial", Font.BOLD, 14));
        title2.setForeground(new Color(31, 58, 147));

        // ================= DROPDOWNS =================
        difficultyBox = new JComboBox<>(new String[]{
                "ALL", "EASY", "MEDIUM", "HARD"
        });

        quizCombo = new JComboBox<>();

        styleCombo(difficultyBox);
        styleCombo(quizCombo);

        // ================= BUTTON =================
        JButton startBtn = new JButton("Start Quiz");

        startBtn.setBackground(new Color(47, 128, 237));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFont(new Font("Arial", Font.BOLD, 14));
        startBtn.setFocusPainted(false);

        // ================= ADD =================
        add(title1);
        add(difficultyBox);
        add(title2);
        add(quizCombo);
        add(startBtn);

        loadQuizzes("ALL");

        difficultyBox.addActionListener(e -> {
            String selected = (String) difficultyBox.getSelectedItem();
            loadQuizzes(selected);
        });

        startBtn.addActionListener(e -> {

            Quiz selected = (Quiz) quizCombo.getSelectedItem();

            if (selected != null) {

                dispose();

                new QuizFrame(
                        selected.getQuizId(),
                        user
                ).setVisible(true);
            }
        });
    }

    // ================= COMBO STYLE =================
    private void styleCombo(JComboBox<?> box) {
        box.setBackground(Color.WHITE);
        box.setFont(new Font("Arial", Font.PLAIN, 13));
    }

    private void loadQuizzes(String difficulty) {

        quizCombo.removeAllItems();

        QuizDAO dao = new QuizDAO();
        List<Quiz> quizzes = dao.getAllQuizzes();

        List<Quiz> filtered;

        if (difficulty.equals("ALL")) {
            filtered = quizzes;
        } else {
            filtered = quizzes.stream()
                    .filter(q -> q.getDifficulty()
                            .equalsIgnoreCase(difficulty))
                    .collect(Collectors.toList());
        }

        for (Quiz q : filtered) {
            quizCombo.addItem(q);
        }
    }
}