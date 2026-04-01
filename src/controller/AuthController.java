package controller;

import dao.UserDAO;
import model.User;

public class AuthController {
    
    private UserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAO();
    }

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            return null;
        }
        return userDAO.authenticateUser(username, password);
    }

    public String registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            return "Username and password cannot be empty.";
        }
        boolean success = userDAO.createUser(username.trim(), password, "STUDENT");
        return success ? "Success" : "Username already exists or database error.";
    }
}
