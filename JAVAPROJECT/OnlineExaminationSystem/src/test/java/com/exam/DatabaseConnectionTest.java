package com.exam;

import com.exam.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseConnectionTest {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnectionTest.class.getName());

    public static void main(String[] args) {
        testDatabaseConnection();
    }

    public static void testDatabaseConnection() {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            LOGGER.info("Testing database connection...");
            
            // Get a connection from the pool
            connection = DatabaseConnection.getConnection();
            LOGGER.info("✅ Successfully connected to the database!");
            
            // Test a simple query
            statement = connection.createStatement();
            resultSet = statement.executeQuery("SELECT VERSION()");
            
            if (resultSet.next()) {
                String version = resultSet.getString(1);
                LOGGER.info("✅ Database version: " + version);
            }
            
            // Check if the required tables exist
            checkTableExists(connection, "users");
            checkTableExists(connection, "exams");
            checkTableExists(connection, "questions");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "❌ Error testing database connection: " + e.getMessage(), e);
        } finally {
            // Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "Error closing database resources", e);
            }
        }
    }
    
    private static void checkTableExists(Connection connection, String tableName) {
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SHOW TABLES LIKE '" + tableName + "'")) {
            
            if (rs.next()) {
                LOGGER.info("✅ Table found: " + tableName);
            } else {
                LOGGER.warning("⚠️ Table not found: " + tableName);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error checking table " + tableName, e);
        }
    }
}
