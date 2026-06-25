import java.sql.*;

public class TestQuestions {

    public static void main(String[] args) {

        String sql = "SELECT * FROM questions";

        try (Connection conn =
                     DriverManager.getConnection("jdbc:sqlite:quiz.db");
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("question_id"));
                System.out.println("Quiz ID: " + rs.getInt("quiz_id"));
                System.out.println("Q: " + rs.getString("question_text"));
                System.out.println("A: " + rs.getString("option_a"));
                System.out.println("B: " + rs.getString("option_b"));
                System.out.println("C: " + rs.getString("option_c"));
                System.out.println("D: " + rs.getString("option_d"));
                System.out.println("Correct: " + rs.getString("correct_answer"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}