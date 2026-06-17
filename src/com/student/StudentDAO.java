package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// DAO (Data Access Object) class - handles all database operations for Student
public class StudentDAO {

    // 1. Add a new student
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, email, course, age) VALUES (?, ?, ?, ?)";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getCourse());
            pstmt.setInt(4, student.getAge());

            int rowsInserted = pstmt.executeUpdate();

            pstmt.close();
            conn.close();

            if (rowsInserted > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error while adding student: " + e.getMessage());
        }
        return false;
    }

    // 2. Get all students
    public List<Student> getAllStudents() {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setCourse(rs.getString("course"));
                student.setAge(rs.getInt("age"));

                studentList.add(student);
            }

            rs.close();
            pstmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error while fetching students: " + e.getMessage());
        }
        return studentList;
    }

    // 3. Search student by ID
    public Student getStudentById(int id) {
        Student student = null;
        String sql = "SELECT * FROM students WHERE id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setCourse(rs.getString("course"));
                student.setAge(rs.getInt("age"));
            }

            rs.close();
            pstmt.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println("Error while searching student: " + e.getMessage());
        }
        return student;
    }

    // 4. Update student details
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name = ?, email = ?, course = ?, age = ? WHERE id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getCourse());
            pstmt.setInt(4, student.getAge());
            pstmt.setInt(5, student.getId());

            int rowsUpdated = pstmt.executeUpdate();

            pstmt.close();
            conn.close();

            if (rowsUpdated > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error while updating student: " + e.getMessage());
        }
        return false;
    }

    // 5. Delete student by ID
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsDeleted = pstmt.executeUpdate();

            pstmt.close();
            conn.close();

            if (rowsDeleted > 0) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error while deleting student: " + e.getMessage());
        }
        return false;
    }
}
