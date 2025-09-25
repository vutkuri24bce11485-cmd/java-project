package com.exam;

import com.exam.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {
    public static void main(String[] args) {
        System.out.println("🔍 Starting Database Connection Test...");
        System.out.println("======================================");
        
        testDatabaseConnection();
        
        System.out.println("\n✅ Test completed!");
    }
    
    private static void testDatabaseConnection() {
        System.out.println("\n🔌 Testing database connection...");
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("✅ Successfully connected to the database!");
            
            // Get database metadata
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("\n📊 Database Information:");
            System.out.println("   Database: " + metaData.getDatabaseProductName() + " " + metaData.getDatabaseProductVersion());
            System.out.println("   URL: " + metaData.getURL());
            System.out.println("   User: " + metaData.getUserName());
            
            // List all databases
            System.out.println("\n📋 Available databases:");
            try (ResultSet rs = metaData.getCatalogs()) {
                while (rs.next()) {
                    System.out.println("   - " + rs.getString("TABLE_CAT"));
                }
            }
            
            // Check if our database exists
            boolean dbExists = false;
            try (ResultSet rs = metaData.getCatalogs()) {
                while (rs.next()) {
                    if ("online_exam_db".equalsIgnoreCase(rs.getString("TABLE_CAT"))) {
                        dbExists = true;
                        break;
                    }
                }
            }
            
            if (!dbExists) {
                System.out.println("\n❌ Database 'online_exam_db' does not exist!");
                System.out.println("   Please run the following SQL command to create it:");
                System.out.println("   CREATE DATABASE online_exam_db;");
            } else {
                System.out.println("\n✅ Database 'online_exam_db' exists!");
                
                // List tables in our database
                System.out.println("\n📊 Tables in online_exam_db:");
                try (ResultSet tables = metaData.getTables("online_exam_db", null, "%", new String[]{"TABLE"})) {
                    boolean hasTables = false;
                    while (tables.next()) {
                        hasTables = true;
                        System.out.println("   - " + tables.getString("TABLE_NAME"));
                    }
                    if (!hasTables) {
                        System.out.println("   No tables found. Please run the schema script.");
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("\n❌ Failed to connect to the database:");
            System.err.println("   Error Code: " + e.getErrorCode());
            System.err.println("   SQL State: " + e.getSQLState());
            System.err.println("   Message: " + e.getMessage());
            
            System.out.println("\n🔧 Troubleshooting Tips:");
            System.out.println("1. Make sure MySQL server is running");
            System.out.println("2. Check your database credentials in DatabaseConnection.java");
            System.out.println("3. Verify that the database 'online_exam_db' exists");
            System.out.println("4. Ensure your MySQL user has the necessary permissions");
        }
    }
}
