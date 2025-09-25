package com.exam;

import com.exam.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionTest {
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Successfully connected to the database!");
            System.out.println("Database: " + conn.getMetaData().getDatabaseProductName() + 
                             " " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.err.println("Error connecting to the database:");
            e.printStackTrace();
        }
    }
}
