package dao;

import database.DBConnection;
import model.Quiz;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizDAO {

    // CREATE QUIZ
    public boolean createQuiz(Quiz quiz) {

        String sql =
                "INSERT INTO quizzes(title, topic, difficulty) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, quiz.getTitle());
            ps.setString(2, quiz.getTopic());
            ps.setString(3, quiz.getDifficulty());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // GET ALL QUIZZES
    public List<Quiz> getAllQuizzes() {

        List<Quiz> list = new ArrayList<>();

        String sql = "SELECT * FROM quizzes";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Quiz q = new Quiz();

                q.setQuizId(rs.getInt("quiz_id"));
                q.setTitle(rs.getString("title"));
                q.setTopic(rs.getString("topic"));
                q.setDifficulty(rs.getString("difficulty"));

                list.add(q);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // DELETE QUIZ
    public boolean deleteQuiz(int quizId) {

        String sql = "DELETE FROM quizzes WHERE quiz_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // GET QUIZ BY ID
    public Quiz getQuizById(int quizId) {

        String sql = "SELECT * FROM quizzes WHERE quiz_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Quiz q = new Quiz();

                q.setQuizId(rs.getInt("quiz_id"));
                q.setTitle(rs.getString("title"));
                q.setTopic(rs.getString("topic"));
                q.setDifficulty(rs.getString("difficulty"));

                return q;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    // UPDATE QUIZ
    public boolean updateQuiz(Quiz quiz) {

        String sql =
                "UPDATE quizzes SET title=?, topic=?, difficulty=? WHERE quiz_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, quiz.getTitle());
            ps.setString(2, quiz.getTopic());
            ps.setString(3, quiz.getDifficulty());
            ps.setInt(4, quiz.getQuizId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}