package ui;

import dao.QuestionDAO;
import model.Question;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewQuestionFrame extends JFrame {

    private JTextArea area;
    private QuestionDAO dao;
    private int quizId;

    public ViewQuestionFrame(int quizId) {

        this.quizId = quizId;
        dao = new QuestionDAO();

        setTitle("View Questions");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setEditable(false);

        JButton editBtn = new JButton("Edit Question");
        JButton deleteBtn = new JButton("Delete Question");

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);

        add(new JScrollPane(area), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestions();

        editBtn.addActionListener(e -> editQuestion());

        deleteBtn.addActionListener(e -> deleteQuestion());
    }

    // ======================
    // LOAD QUESTIONS
    // ======================
    private void loadQuestions() {

        List<Question> questions =
                dao.getQuestionsByQuiz(quizId);

        StringBuilder sb = new StringBuilder();

        if (questions.isEmpty()) {

            sb.append("No questions found.");

        } else {

            for (Question q : questions) {

                sb.append("Question ID: ")
                        .append(q.getQuestionId())
                        .append("\n");

                sb.append("Question: ")
                        .append(q.getQuestionText())
                        .append("\n");

                sb.append("A. ")
                        .append(q.getOptionA())
                        .append("\n");

                sb.append("B. ")
                        .append(q.getOptionB())
                        .append("\n");

                sb.append("C. ")
                        .append(q.getOptionC())
                        .append("\n");

                sb.append("D. ")
                        .append(q.getOptionD())
                        .append("\n");

                sb.append("Correct Answer: ")
                        .append(q.getCorrectAnswer())
                        .append("\n");

                sb.append("------------------------------------\n");
            }
        }

        area.setText(sb.toString());
    }

    // ======================
    // EDIT QUESTION
    // ======================
    private void editQuestion() {

        String input =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Question ID:");

        if (input == null)
            return;

        int questionId = Integer.parseInt(input);

        Question q = dao.getQuestionById(questionId);

        if (q == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Question not found.");

            return;
        }

        String question =
                JOptionPane.showInputDialog(
                        this,
                        "Question:",
                        q.getQuestionText());

        String a =
                JOptionPane.showInputDialog(
                        this,
                        "Option A:",
                        q.getOptionA());

        String b =
                JOptionPane.showInputDialog(
                        this,
                        "Option B:",
                        q.getOptionB());

        String c =
                JOptionPane.showInputDialog(
                        this,
                        "Option C:",
                        q.getOptionC());

        String d =
                JOptionPane.showInputDialog(
                        this,
                        "Option D:",
                        q.getOptionD());

        String correct =
                JOptionPane.showInputDialog(
                        this,
                        "Correct Answer:",
                        q.getCorrectAnswer());

        q.setQuestionText(question);
        q.setOptionA(a);
        q.setOptionB(b);
        q.setOptionC(c);
        q.setOptionD(d);
        q.setCorrectAnswer(correct);

        if (dao.updateQuestion(q)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Question updated.");

            loadQuestions();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Update failed.");
        }
    }

    // ======================
    // DELETE QUESTION
    // ======================
    private void deleteQuestion() {

        String input =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Question ID:");

        if (input == null)
            return;

        int questionId = Integer.parseInt(input);

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete Question ID " + questionId + "?");

        if (choice == JOptionPane.YES_OPTION) {

            if (dao.deleteQuestion(questionId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Question deleted.");

                loadQuestions();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Question not found.");
            }
        }
    }
}