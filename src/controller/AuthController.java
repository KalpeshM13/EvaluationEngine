package controller;

import dao.UserDAO;
import model.User;

public class AuthController {
    
    private UserDAO userDAO;

    public AuthController() {
        this.userDAO = new UserDAO();
    }

    // Returns the authenticated User if valid, otherwise null
    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            return null;
        }
        return userDAO.authenticateUser(username, password);
    }
}
