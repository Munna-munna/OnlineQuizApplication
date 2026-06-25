package dao;

import database.DBConnection;
import model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    // =========================
    // ADD QUESTION
    // =========================
    public boolean addQuestion(Question q) {

        String sql = "INSERT INTO questions "
                + "(quiz_id, question_text, option_a, option_b, option_c, option_d, correct_answer) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, q.getQuizId());
            ps.setString(2, q.getQuestionText());
            ps.setString(3, q.getOptionA());
            ps.setString(4, q.getOptionB());
            ps.setString(5, q.getOptionC());
            ps.setString(6, q.getOptionD());
            ps.setString(7, q.getCorrectAnswer());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // GET QUESTIONS BY QUIZ ID
    // =========================
    public List<Question> getQuestionsByQuiz(int quizId) {

        List<Question> list = new ArrayList<>();

        String sql = "SELECT * FROM questions WHERE quiz_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Question q = new Question();

                q.setQuestionId(rs.getInt("question_id"));
                q.setQuizId(rs.getInt("quiz_id"));
                q.setQuestionText(rs.getString("question_text"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrectAnswer(rs.getString("correct_answer"));

                list.add(q);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }


    // =========================
    // DELETE QUESTIONS BY QUIZ
    // =========================
    public boolean deleteQuestionsByQuiz(int quizId) {

        String sql = "DELETE FROM questions WHERE quiz_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // GET QUESTION BY ID
    // =========================
    public Question getQuestionById(int questionId) {

        String sql = "SELECT * FROM questions WHERE question_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Question q = new Question();

                q.setQuestionId(rs.getInt("question_id"));
                q.setQuizId(rs.getInt("quiz_id"));
                q.setQuestionText(rs.getString("question_text"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrectAnswer(rs.getString("correct_answer"));

                return q;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    // =========================
    // UPDATE QUESTION
    // =========================
    public boolean updateQuestion(Question q) {

        String sql =
                "UPDATE questions SET " +
                "question_text=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_answer=? " +
                "WHERE question_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, q.getQuestionText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, q.getCorrectAnswer());
            ps.setInt(7, q.getQuestionId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    // =========================
    // DELETE SINGLE QUESTION
    // =========================
    public boolean deleteQuestion(int questionId) {

        String sql = "DELETE FROM questions WHERE question_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, questionId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}