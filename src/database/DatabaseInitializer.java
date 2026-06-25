package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import security.PasswordUtil;

public class DatabaseInitializer {





    // =========================
    // CREATE DEFAULT ADMIN
    // =========================
    public static void createDefaultAdmin(Connection conn) {

        String checkSql = "SELECT COUNT(*) FROM users WHERE username = 'admin'";

        String insertSql =
                "INSERT INTO users(username, email, password_hash, salt, role) VALUES (?, ?, ?, ?, ?)";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(checkSql)) {

            rs.next();

            if (rs.getInt(1) == 0) {

                String username = "admin";
                String email = "admin@gmail.com";
                String password = "admin123";

                String salt = PasswordUtil.generateSalt();
                String hash = PasswordUtil.hashPassword(password, salt);

                PreparedStatement ps = conn.prepareStatement(insertSql);
                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, hash);
                ps.setString(4, salt);
                ps.setString(5, "ADMIN");

                ps.executeUpdate();

                System.out.println("ADMIN CREATED: admin / admin123");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // INITIALIZE DATABASE
    // =========================
    public static void initializeDatabase() {

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // USERS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users(
                    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT UNIQUE NOT NULL,
                    email TEXT NOT NULL,
                    password_hash TEXT NOT NULL,
                    salt TEXT NOT NULL,
                    role TEXT NOT NULL
                )
            """);

            // QUIZZES TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS quizzes(
                    quiz_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    topic TEXT,
                    difficulty TEXT
                )
            """);

            // QUESTIONS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS questions(
                    question_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    quiz_id INTEGER,
                    question_text TEXT NOT NULL,
                    option_a TEXT,
                    option_b TEXT,
                    option_c TEXT,
                    option_d TEXT,
                    correct_answer TEXT,
                    FOREIGN KEY(quiz_id) REFERENCES quizzes(quiz_id)
                )
            """);

            // ATTEMPTS TABLE
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS attempts(
                    attempt_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER,
                    quiz_id INTEGER,
                    score INTEGER,
                    total_questions INTEGER,
                    percentage REAL,
                    attempt_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY(user_id) REFERENCES users(user_id),
                    FOREIGN KEY(quiz_id) REFERENCES quizzes(quiz_id)
                )
            """);

            // ⭐ IMPORTANT FIX (THIS WAS MISSING)
            createDefaultAdmin(conn);

            System.out.println("Database Initialized Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}