package com.exam.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConnection {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final String URL = "jdbc:mysql://localhost:3306/online_exam_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "Nikhil@2006";
    private static volatile DataSource dataSource;
    
    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            initializeDataSource();
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "MySQL JDBC Driver not found. Make sure you have added MySQL Connector/J to your classpath.", e);
            throw new RuntimeException("Failed to load MySQL JDBC Driver", e);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error initializing database connection pool", e);
            throw new RuntimeException("Failed to initialize database connection pool", e);
        }
    }
    
    private static void initializeDataSource() {
        if (dataSource == null) {
            synchronized (DatabaseConnection.class) {
                if (dataSource == null) {
                    BasicDataSource ds = new BasicDataSource();
                    ds.setUrl(URL);
                    ds.setUsername(USER);
                    ds.setPassword(PASSWORD);
                    
                    // Connection pool configuration
                    ds.setInitialSize(5);
                    ds.setMaxTotal(20);
                    ds.setMaxIdle(10);
                    ds.setMinIdle(5);
                    ds.setMaxWaitMillis(10000); // 10 seconds
                    
                    // Connection validation
                    ds.setValidationQuery("SELECT 1");
                    ds.setTestOnBorrow(true);
                    ds.setTestWhileIdle(true);
                    ds.setTimeBetweenEvictionRunsMillis(30000);
                    
                    dataSource = ds;
                    LOGGER.info("Database connection pool initialized successfully");
                }
            }
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            initializeDataSource();
        }
        return dataSource.getConnection();
    }
    
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Error closing database connection", e);
            }
        }
    }
    
    public static void close(AutoCloseable... resources) {
        for (AutoCloseable resource : resources) {
            if (resource != null) {
                try {
                    resource.close();
                } catch (Exception e) {
                    LOGGER.log(Level.SEVERE, "Error closing resource", e);
                }
            }
        }
    }
}
