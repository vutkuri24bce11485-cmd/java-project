package com.exam.service;

import com.exam.dao.UserDAO;
import com.exam.model.User;

public class UserService {
    private UserDAO userDAO;
    
    public UserService() {
        this.userDAO = new UserDAO();
    }
    
    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return null;
        }
        return userDAO.authenticate(username, password);
    }
    
    public boolean register(User user) {
        if (user == null || 
            user.getUsername() == null || user.getUsername().trim().isEmpty() ||
            user.getPassword() == null || user.getPassword().trim().isEmpty() ||
            user.getName() == null || user.getName().trim().isEmpty() ||
            user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            return false;
        }
        
        // Default role is student for registration
        user.setRole("student");
        return userDAO.register(user);
    }
}
