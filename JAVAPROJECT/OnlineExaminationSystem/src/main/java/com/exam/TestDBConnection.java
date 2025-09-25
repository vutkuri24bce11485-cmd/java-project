package com.exam;

import com.exam.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class TestDBConnection {
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            System.out.println("✅ Successfully connected to the database!");
            System.out.println("Database: " + conn.getMetaData().getDatabaseProductName() + 
                             " " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.err.println("❌ Error connecting to the database:");
            e.printStackTrace();
            
            // Print more detailed error information
            System.err.println("\nError details:");
            System.err.println("Error Code: " + e.getErrorCode());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Message: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Unexpected error:");
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection:");
                    e.printStackTrace();
                }
            }
        }
    }
}
