package ui;

import dao.QuestionDAO;
import model.Question;

import javax.swing.*;
import java.awt.*;

public class AddQuestionFrame extends JFrame {

    private JTextField quizIdField;
    private JTextField questionField;
    private JTextField aField;
    private JTextField bField;
    private JTextField cField;
    private JTextField dField;
    private JTextField answerField;

    private QuestionDAO dao = new QuestionDAO();

    public AddQuestionFrame() {

        setTitle("Add Question");
        setSize(400, 400);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(8, 2, 10, 10));

        quizIdField = new JTextField();
        questionField = new JTextField();
        aField = new JTextField();
        bField = new JTextField();
        cField = new JTextField();
        dField = new JTextField();
        answerField = new JTextField();

        JButton save = new JButton("Save Question");

        add(new JLabel("Quiz ID:"));
        add(quizIdField);

        add(new JLabel("Question:"));
        add(questionField);

        add(new JLabel("Option A:"));
        add(aField);

        add(new JLabel("Option B:"));
        add(bField);

        add(new JLabel("Option C:"));
        add(cField);

        add(new JLabel("Option D:"));
        add(dField);

        add(new JLabel("Correct Answer (A/B/C/D):"));
        add(answerField);

        add(save);

        save.addActionListener(e -> saveQuestion());
    }

    private void saveQuestion() {

        Question q = new Question(
                Integer.parseInt(quizIdField.getText()),
                questionField.getText(),
                aField.getText(),
                bField.getText(),
                cField.getText(),
                dField.getText(),
                answerField.getText()
        );

        boolean success = dao.addQuestion(q);

        if (success) {
            JOptionPane.showMessageDialog(this, "Question Added");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error");
        }
    }
}
