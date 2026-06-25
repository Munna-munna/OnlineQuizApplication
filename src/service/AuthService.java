package service;

import dao.UserDAO;
import model.User;
import security.PasswordUtil;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    // =========================
    // REGISTER
    // =========================
    public String register(String username,
                           String email,
                           String password,
                           String confirmPassword,
                           String role) {

        try {

            if (username == null || username.trim().isEmpty()) {
                return "Username cannot be empty";
            }

            if (email == null || email.trim().isEmpty()) {
                return "Email cannot be empty";
            }

            if (password == null || password.isEmpty()) {
                return "Password cannot be empty";
            }

            if (!password.equals(confirmPassword)) {
                return "Passwords do not match";
            }

            if (userDAO.usernameExists(username)) {
                return "Username already exists";
            }

            String salt = PasswordUtil.generateSalt();
            String hash = PasswordUtil.hashPassword(password, salt);

            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(hash);
            user.setSalt(salt);
            user.setRole(role);

            boolean saved = userDAO.saveUser(user);

            if (saved) {
                return "Registration Successful";
            }

            return "Registration Failed";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    // =========================
    // LOGIN
    // =========================
    public User login(String username, String password) {

        User user = userDAO.findByUsername(username);

        if (user == null) {
            return null;
        }

        boolean valid = PasswordUtil.verifyPassword(
                password,
                user.getPasswordHash(),
                user.getSalt()
        );

        return valid ? user : null;
    }
}