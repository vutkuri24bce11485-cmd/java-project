package com.exam;

import com.exam.model.User;
import com.exam.service.UserService;
import com.exam.util.DatabaseConnection;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OnlineExamSystem {
    private static final Logger LOGGER = Logger.getLogger(OnlineExamSystem.class.getName());
    private static User currentUser = null;
    private static final Scanner scanner = new Scanner(System.in);
    private static UserService userService;
    
    public static void main(String[] args) {
        try {
            // Initialize services
            userService = new UserService();
            
            System.out.println("\n=== Welcome to Online Examination System ===\n");
            showMainMenu();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "An unexpected error occurred: " + e.getMessage(), e);
            System.err.println("\n❌ An unexpected error occurred. Please check the logs for more details.");
        } finally {
            scanner.close();
            System.out.println("\nThank you for using Online Examination System. Goodbye!");
        }
    }
    
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput(1, 3);
            
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    System.out.println("\nThank you for using Online Examination System. Goodbye!");
                    return;
            }
            
            if (currentUser != null) {
                if (currentUser.getRole().equals("admin")) {
                    showAdminMenu();
                } else {
                    showStudentMenu();
                }
                currentUser = null; // Logout
            }
        }
    }
    
    private static void login() {
        System.out.println("\n=== Login ===");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        
        if (username.isEmpty()) {
            System.out.println("\n❌ Username cannot be empty. Please try again.");
            return;
        }
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        try {
            currentUser = userService.login(username, password);
            if (currentUser != null) {
                System.out.println("\n✅ Login successful! Welcome, " + currentUser.getName() + "!");
            } else {
                System.out.println("\n❌ Invalid username or password. Please try again.");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error during login: " + e.getMessage(), e);
            System.out.println("\n❌ An error occurred during login. Please try again later.");
        }
    }
    
    private static void register() {
        System.out.println("\n=== Student Registration ===");
        
        // Get user input with validation
        String name;
        do {
            System.out.print("Full Name (required): ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please try again.");
            }
        } while (name.isEmpty());
        
        String email;
        do {
            System.out.print("Email (required): ");
            email = scanner.nextLine().trim();
            if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                System.out.println("Please enter a valid email address.");
            }
        } while (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$"));
        
        String username;
        do {
            System.out.print("Username (required, min 4 chars): ");
            username = scanner.nextLine().trim();
            if (username.length() < 4) {
                System.out.println("Username must be at least 4 characters long.");
            }
        } while (username.length() < 4);
        
        String password;
        do {
            System.out.print("Password (required, min 6 chars): ");
            password = scanner.nextLine();
            if (password.length() < 6) {
                System.out.println("Password must be at least 6 characters long.");
            }
        } while (password.length() < 6);
        
        try {
            User newUser = new User();
            newUser.setName(name);
            newUser.setEmail(email);
            newUser.setUsername(username);
            newUser.setPassword(password);
            
            if (userService.register(newUser)) {
                System.out.println("\n✅ Registration successful! You can now login with your credentials.");
            } else {
                System.out.println("\n❌ Registration failed. The username or email might already be taken.");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error during registration: " + e.getMessage(), e);
            System.out.println("\n❌ An error occurred during registration. Please try again later.");
        }
    }
    
    private static void showAdminMenu() {
        while (true) {
            System.out.println("\n=== Admin Dashboard ===");
            System.out.println("1. Manage Questions");
            System.out.println("2. View Results");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput(1, 3);
            
            switch (choice) {
                case 1:
                    manageQuestions();
                    break;
                case 2:
                    viewResults();
                    break;
                case 3:
                    System.out.println("\nLogging out...");
                    return;
            }
        }
    }
    
    private static void manageQuestions() {
        System.out.println("\n=== Question Management ===");
        // Implementation for managing questions
        System.out.println("Question management feature will be implemented here.");
    }
    
    private static void viewResults() {
        System.out.println("\n=== View Results ===");
        // Implementation for viewing results
        System.out.println("Results viewing feature will be implemented here.");
    }
    
    private static void showStudentMenu() {
        while (true) {
            System.out.println("\n=== Student Dashboard ===");
            System.out.println("1. Take Exam");
            System.out.println("2. View Previous Results");
            System.out.println("3. Update Profile");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput(1, 4);
            
            switch (choice) {
                case 1:
                    takeExam();
                    break;
                case 2:
                    viewPreviousResults();
                    break;
                case 3:
                    updateProfile();
                    break;
                case 4:
                    System.out.println("\nLogging out...");
                    return;
            }
        }
    }
    
    private static void takeExam() {
        System.out.println("\n=== Take Exam ===");
        // Implementation for taking exam
        System.out.println("Exam taking feature will be implemented here.");
    }
    
    private static void viewPreviousResults() {
        System.out.println("\n=== Your Previous Results ===");
        // Implementation for viewing previous results
        System.out.println("Previous results will be displayed here.");
    }
    
    private static void updateProfile() {
        System.out.println("\n=== Update Profile ===");
        // Implementation for updating profile
        System.out.println("Profile update feature will be implemented here.");
    }
    
    private static int getIntInput(int min, int max) {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}

