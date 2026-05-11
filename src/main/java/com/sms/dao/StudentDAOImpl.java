package com.sms.dao;

import com.sms.model.Student;
import com.sms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void initializeTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS students (
                    id         INTEGER PRIMARY KEY AUTOINCREMENT,
                    name       TEXT    NOT NULL,
                    email      TEXT    NOT NULL UNIQUE,
                    phone      TEXT,
                    department TEXT,
                    cgpa       REAL    CHECK(cgpa >= 0.0 AND cgpa <= 10.0),
                    year       INTEGER CHECK(year >= 1 AND year <= 4)
                );
                """;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("[DB] Students table ready.");
        } catch (SQLException e) {
            System.err.println("[DB] Error initializing table: " + e.getMessage());
        }
    }

    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (name, email, phone, department, cgpa, year) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getDepartment());
            pstmt.setDouble(5, student.getCgpa());
            pstmt.setInt(6, student.getYear());
            pstmt.executeUpdate();
            System.out.println("[✔] Student added: " + student.getName());
        } catch (SQLException e) {
            System.err.println("[✘] Error adding student: " + e.getMessage());
        }
    }

    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("[✘] Error fetching student: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("[✘] Error fetching students: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Student> searchByName(String name) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("[✘] Error searching students: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Student> getStudentsByDepartment(String department) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE department = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, department);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("[✘] Error fetching by department: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, email=?, phone=?, department=?, cgpa=?, year=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getDepartment());
            pstmt.setDouble(5, student.getCgpa());
            pstmt.setInt(6, student.getYear());
            pstmt.setInt(7, student.getId());
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("[✔] Student updated: ID " + student.getId());
            else System.out.println("[!] No student found with ID: " + student.getId());
        } catch (SQLException e) {
            System.err.println("[✘] Error updating student: " + e.getMessage());
        }
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("[✔] Student deleted: ID " + id);
            else System.out.println("[!] No student found with ID: " + id);
        } catch (SQLException e) {
            System.err.println("[✘] Error deleting student: " + e.getMessage());
        }
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("department"),
                rs.getDouble("cgpa"),
                rs.getInt("year")
        );
    }
}
