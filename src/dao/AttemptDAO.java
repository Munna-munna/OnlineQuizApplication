package dao;

import database.DBConnection;
import model.Attempt;
import model.UserReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AttemptDAO {

    // ==================================================
    // 1. SAVE ATTEMPT (USER QUIZ RESULT)
    // ==================================================
    public boolean saveAttempt(int userId,
                               int quizId,
                               int score,
                               int totalQuestions,
                               double percentage) {

        String sql =
                "INSERT INTO attempts " +
                "(user_id, quiz_id, score, total_questions, percentage) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, quizId);
            ps.setInt(3, score);
            ps.setInt(4, totalQuestions);
            ps.setDouble(5, percentage);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==================================================
    // 2. USER HISTORY (VIEW ATTEMPTS)
    // ==================================================
    public List<Attempt> getAttemptsByUser(int userId) {

        List<Attempt> list = new ArrayList<>();

        String sql =
                "SELECT * FROM attempts WHERE user_id = ? ORDER BY attempt_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Attempt a = new Attempt();

                a.setAttemptId(rs.getInt("attempt_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setQuizId(rs.getInt("quiz_id"));
                a.setScore(rs.getInt("score"));
                a.setTotalQuestions(rs.getInt("total_questions"));
                a.setPercentage(rs.getDouble("percentage"));
                a.setAttemptDate(rs.getString("attempt_date"));

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ==================================================
    // 3. ADMIN ANALYTICS REPORT (FULL DASHBOARD DATA)
    // ==================================================
    public List<UserReport> getUserAnalyticsReport() {

        List<UserReport> list = new ArrayList<>();

        String sql =
                "SELECT u.username, " +
                "COUNT(a.attempt_id) AS total_attempts, " +
                "AVG(a.percentage) AS avg_percentage, " +
                "MAX(a.percentage) AS best_percentage, " +
                "MAX(a.attempt_date) AS last_attempt " +
                "FROM attempts a " +
                "JOIN users u ON a.user_id = u.user_id " +
                "GROUP BY a.user_id, u.username";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                UserReport r = new UserReport();

                r.setUsername(rs.getString("username"));
                r.setTotalAttempts(rs.getInt("total_attempts"));
                r.setAvgPercentage(rs.getDouble("avg_percentage"));
                r.setBestPercentage(rs.getDouble("best_percentage"));
                r.setLastAttempt(rs.getString("last_attempt"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ==================================================
    // 4. LEADERBOARD (TOP 10 USERS)
    // ==================================================
    public List<UserReport> getLeaderboard() {

        List<UserReport> list = new ArrayList<>();

        String sql =
                "SELECT u.username, " +
                "MAX(a.percentage) AS best_percentage, " +
                "COUNT(a.attempt_id) AS total_attempts " +
                "FROM attempts a " +
                "JOIN users u ON a.user_id = u.user_id " +
                "GROUP BY a.user_id, u.username " +
                "ORDER BY best_percentage DESC " +
                "LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                UserReport r = new UserReport();

                r.setUsername(rs.getString("username"));
                r.setBestPercentage(rs.getDouble("best_percentage"));
                r.setTotalAttempts(rs.getInt("total_attempts"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}