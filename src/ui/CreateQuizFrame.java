package ui;

import dao.QuizDAO;
import model.Quiz;

import javax.swing.*;
import java.awt.*;

public class CreateQuizFrame extends JFrame {

    private JTextField titleField;
    private JTextField topicField;
    private JTextField difficultyField;

    private QuizDAO quizDAO = new QuizDAO();

    public CreateQuizFrame() {

        setTitle("Create Quiz");
        setSize(350, 250);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 10, 10));

        titleField = new JTextField();
        topicField = new JTextField();
        difficultyField = new JTextField();

        JButton saveBtn = new JButton("Save Quiz");

        add(new JLabel("Title:"));
        add(titleField);

        add(new JLabel("Topic:"));
        add(topicField);

        add(new JLabel("Difficulty:"));
        add(difficultyField);

        add(saveBtn);

        saveBtn.addActionListener(e -> saveQuiz());
    }

    private void saveQuiz() {

        Quiz quiz = new Quiz(
                titleField.getText(),
                topicField.getText(),
                difficultyField.getText()
        );

        boolean success = quizDAO.createQuiz(quiz);

        if (success) {
            JOptionPane.showMessageDialog(this, "Quiz Created Successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error Creating Quiz");
        }
    }
}