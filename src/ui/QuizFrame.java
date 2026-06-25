package ui;

import dao.AttemptDAO;
import dao.QuestionDAO;
import model.Question;
import model.User;
import util.CertificateGenerator;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Collections;
import java.util.List;

public class QuizFrame extends JFrame {

    private User user;
    private int quizId;

    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JLabel timerLabel;

    private JRadioButton optionA;
    private JRadioButton optionB;
    private JRadioButton optionC;
    private JRadioButton optionD;

    private ButtonGroup group;

    private JButton submitBtn;
    private JButton nextBtn;

    private javax.swing.Timer timer;
    private int remainingSeconds;

    public QuizFrame(int quizId, User user) {

        this.quizId = quizId;
        this.user = user;

        questions = new QuestionDAO().getQuestionsByQuiz(quizId);

        if (questions == null || questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions found!");
            dispose();
            return;
        }

        // RANDOM QUESTIONS
        Collections.shuffle(questions);

        // TIMER (1 min per question)
        remainingSeconds = questions.size() * 60;

        setTitle("Quiz Engine");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        questionLabel = new JLabel();
        questionLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        timerLabel = new JLabel();
        timerLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();

        group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        group.add(optionC);
        group.add(optionD);

        JPanel centerPanel = new JPanel(new GridLayout(4, 1));
        centerPanel.add(optionA);
        centerPanel.add(optionB);
        centerPanel.add(optionC);
        centerPanel.add(optionD);

        submitBtn = new JButton("Submit");
        nextBtn = new JButton("Next");
        nextBtn.setEnabled(false);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(submitBtn);
        bottomPanel.add(nextBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(questionLabel, BorderLayout.WEST);
        topPanel.add(timerLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion();

        submitBtn.addActionListener(e -> checkAnswer());
        nextBtn.addActionListener(e -> nextQuestion());

        startTimer();
    }

    private void loadQuestion() {

        Question q = questions.get(currentIndex);

        questionLabel.setText(
                "Q" + (currentIndex + 1)
                        + ": "
                        + q.getQuestionText()
        );

        optionA.setText("A. " + q.getOptionA());
        optionB.setText("B. " + q.getOptionB());
        optionC.setText("C. " + q.getOptionC());
        optionD.setText("D. " + q.getOptionD());

        group.clearSelection();

        // Enable options again for next question
        optionA.setEnabled(true);
        optionB.setEnabled(true);
        optionC.setEnabled(true);
        optionD.setEnabled(true);

        submitBtn.setEnabled(true);
        nextBtn.setEnabled(false);
    }

    private void checkAnswer() {

        String selected = "";

        if (optionA.isSelected())
            selected = "A";
        else if (optionB.isSelected())
            selected = "B";
        else if (optionC.isSelected())
            selected = "C";
        else if (optionD.isSelected())
            selected = "D";

        if (selected.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an answer!"
            );

            return;
        }

        Question q = questions.get(currentIndex);

        if (selected.equalsIgnoreCase(q.getCorrectAnswer())) {

            score++;

            JOptionPane.showMessageDialog(
                    this,
                    "✅ Correct Answer!"
            );

        } else {

            String correctAnswerText = "";

            switch (q.getCorrectAnswer().toUpperCase()) {

                case "A":
                    correctAnswerText = q.getOptionA();
                    break;

                case "B":
                    correctAnswerText = q.getOptionB();
                    break;

                case "C":
                    correctAnswerText = q.getOptionC();
                    break;

                case "D":
                    correctAnswerText = q.getOptionD();
                    break;
            }

            JOptionPane.showMessageDialog(
                    this,
                    "❌ Wrong Answer!\n\nCorrect Answer:\n"
                            + q.getCorrectAnswer()
                            + ". "
                            + correctAnswerText
            );
        }

        // Disable options after submit
        optionA.setEnabled(false);
        optionB.setEnabled(false);
        optionC.setEnabled(false);
        optionD.setEnabled(false);

        submitBtn.setEnabled(false);
        nextBtn.setEnabled(true);
    }
    private void nextQuestion() {

        currentIndex++;

        if (currentIndex < questions.size()) {
            loadQuestion();
        } else {
            showResult();
        }
    }

    private void startTimer() {

        updateTimerLabel();

        timer = new javax.swing.Timer(1000, e -> {

            remainingSeconds--;
            updateTimerLabel();

            if (remainingSeconds <= 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Time is over!");
                showResult();
            }
        });

        timer.start();
    }

    private void updateTimerLabel() {

        int m = remainingSeconds / 60;
        int s = remainingSeconds % 60;

        timerLabel.setText(String.format("Time Left: %02d:%02d", m, s));
    }

    private void showResult() {

        if (timer != null) timer.stop();

        double percentage = (score * 100.0) / questions.size();

        new AttemptDAO().saveAttempt(
                user.getUserId(),
                quizId,
                score,
                questions.size(),
                percentage
        );

        // =========================
        // CERTIFICATE GENERATION
        // =========================
        String filePath = null;

        if (percentage >= 50) {
            filePath = CertificateGenerator.generateCertificate(
                    user.getUsername(),
                    "Quiz " + quizId,
                    score,
                    percentage
            );
        }

        String msg =
                "Quiz Completed!\n\n" +
                "User: " + user.getUsername() + "\n" +
                "Score: " + score + "/" + questions.size() + "\n" +
                "Percentage: " + String.format("%.2f", percentage) + "%";

        if (filePath != null) {
            msg += "\n\nCertificate Generated!";
        }

        JOptionPane.showMessageDialog(this, msg);

        // OPEN CERTIFICATE OPTION
        if (filePath != null) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Open Certificate?",
                    "Certificate Ready",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                try {
                    Desktop.getDesktop().open(new File(filePath));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        dispose();
    }
}