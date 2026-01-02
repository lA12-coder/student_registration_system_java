package com.studentregistration.dao;

import com.studentregistration.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for students table. Uses PreparedStatements to prevent SQL injection.
 */
public class StudentDAO {

    public boolean isEmailExists(String email) throws SQLException {
        String sql = "SELECT 1 FROM students WHERE email = ? LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, email, year) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, student.getName());
            stmt.setString(2, student.getEmail());
            stmt.setInt(3, student.getYear());
            int affected = stmt.executeUpdate();
            if (affected == 0) return false;
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) student.setId(rs.getInt(1));
            }
            return true;
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, name, email, year FROM students ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("year")
                );
                list.add(s);
            }
        }
        return list;
    }
}