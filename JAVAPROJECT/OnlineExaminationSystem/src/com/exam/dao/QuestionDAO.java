package com.exam.dao;

import com.exam.model.Question;
import com.exam.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QuestionDAO {
    private static final Logger LOGGER = Logger.getLogger(QuestionDAO.class.getName());
    
    public QuestionDAO() {
        // Connection will be obtained per operation
    }
    
    public boolean addQuestion(Question question) {
        if (question == null) {
            LOGGER.warning("Attempted to add null question");
            return false;
        }
        
        Connection connection = null;
        PreparedStatement stmt = null;
        ResultSet generatedKeys = null;
        
        String sql = "INSERT INTO questions (question_text, option1, option2, option3, option4, " +
                    "correct_option, marks, subject, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    
        try {
            connection = DatabaseConnection.getConnection();
            stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, question.getQuestionText());
            stmt.setString(2, question.getOption1());
            stmt.setString(3, question.getOption2());
            stmt.setString(4, question.getOption3());
            stmt.setString(5, question.getOption4());
            stmt.setInt(6, question.getCorrectOption());
            stmt.setInt(7, question.getMarks());
            stmt.setString(8, question.getSubject());
            stmt.setInt(9, question.getCreatedBy());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                LOGGER.warning("Creating question failed, no rows affected.");
                return false;
            }
            
            generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                question.setId(generatedKeys.getInt(1));
                return true;
            } else {
                LOGGER.warning("Creating question failed, no ID obtained.");
                return false;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error adding question: " + e.getMessage(), e);
            return false;
        } finally {
            // Use this pattern if your DatabaseConnection class does not have the exact overloads
            if (generatedKeys != null) try { generatedKeys.close(); } catch (Exception e) {}
            if (stmt != null) try { stmt.close(); } catch (Exception e) {}
            if (connection != null) try { connection.close(); } catch (Exception e) {}
        }
    }
    
    public List<Question> getQuestionsBySubject(String subject) {
        List<Question> questions = new ArrayList<>();
        
        if (subject == null || subject.trim().isEmpty()) {
            LOGGER.warning("Invalid subject provided for getQuestionsBySubject");
            return questions;
        }
        
        Connection connection = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        String sql = "SELECT * FROM questions WHERE subject = ?";
        
        try {
            connection = DatabaseConnection.getConnection();
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, subject);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Question question = new Question();
                question.setId(rs.getInt("id"));
                question.setQuestionText(rs.getString("question_text"));
                question.setOption1(rs.getString("option1"));
                question.setOption2(rs.getString("option2"));
                question.setOption3(rs.getString("option3"));
                question.setOption4(rs.getString("option4"));
                question.setCorrectOption(rs.getInt("correct_option"));
                question.setMarks(rs.getInt("marks"));
                question.setSubject(rs.getString("subject"));
                question.setCreatedBy(rs.getInt("created_by"));
                questions.add(question);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving questions: " + e.getMessage(), e);
        } finally {
            if (rs != null) try { rs.close(); } catch (Exception e) {}
            if (stmt != null) try { stmt.close(); } catch (Exception e) {}
            if (connection != null) try { connection.close(); } catch (Exception e) {}
        }
        return questions;
    }
    
    public boolean deleteQuestion(int questionId) {
        if (questionId <= 0) {
            LOGGER.warning("Invalid question ID provided for deletion: " + questionId);
            return false;
        }
        
        Connection connection = null;
        PreparedStatement stmt = null;
        
        String sql = "DELETE FROM questions WHERE id = ?";
        
        try {
            connection = DatabaseConnection.getConnection();
            stmt = connection.prepareStatement(sql);
            stmt.setInt(1, questionId);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                LOGGER.warning("No question found with ID: " + questionId);
                return false;
            }
            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting question: " + e.getMessage(), e);
            return false;
        } finally {
            if (stmt != null) try { stmt.close(); } catch (Exception e) {}
            if (connection != null) try { connection.close(); } catch (Exception e) {}
        }
    }
}
