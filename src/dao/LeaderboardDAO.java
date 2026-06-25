package dao;

import database.DBConnection;
import model.LeaderboardRow;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardDAO {

    public List<LeaderboardRow> getTopUsers() {

        List<LeaderboardRow> list = new ArrayList<>();

        String sql =
                "SELECT u.username, " +
                "SUM(a.score) AS total_score, " +
                "AVG(a.percentage) AS avg_percentage " +
                "FROM users u " +
                "JOIN attempts a ON u.user_id = a.user_id " +
                "GROUP BY u.user_id " +
                "ORDER BY total_score DESC " +
                "LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                LeaderboardRow row = new LeaderboardRow();

                row.setUsername(rs.getString("username"));
                row.setTotalScore(rs.getInt("total_score"));
                row.setAvgPercentage(rs.getDouble("avg_percentage"));

                list.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}