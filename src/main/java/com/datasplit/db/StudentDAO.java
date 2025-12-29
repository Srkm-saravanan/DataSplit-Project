package com.datasplit.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.datasplit.model.StudentFullProfile;

public class StudentDAO {

    private final String url = "jdbc:mysql://localhost:3306/datasplitwork?useSSL=false&serverTimezone=UTC";
    private final String username = "root";
    private final String password = "mysql";

    /**
     * Saves the complete student profile into a single table (student_table)
     * All fields are stored in one row - "Grand Master" table approach
     */
    public boolean saveStudent(StudentFullProfile student) {
        String sql = """
            INSERT INTO student_table (
                student_id, name, class, age, dob, 
                father_name, mother_name, mother_tongue, native_place, 
                income, phone_number, email, aadhar_number
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getStudentClass());
            ps.setInt(4, student.getAge());
            ps.setString(5, student.getDob());               // expected: 'YYYY-MM-DD'
            ps.setString(6, student.getFatherName());
            ps.setString(7, student.getMotherName());
            ps.setString(8, student.getMotherTongue());
            ps.setString(9, student.getNativePlace());
            ps.setDouble(10, student.getIncome());           // assuming income is numeric
            ps.setString(11, student.getPhoneNumber());
            ps.setString(12, student.getEmail());
            ps.setString(13, student.getAadharNumber());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves ALL students from the single "Grand Master" table
     * This version handles all 13 fields directly
     */
    public List<StudentFullProfile> getAllStudents() {
        List<StudentFullProfile> list = new ArrayList<>();
        String sql = "SELECT * FROM student_table ORDER BY student_id ASC";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                StudentFullProfile s = new StudentFullProfile();
                
                s.setStudentId(rs.getString("student_id"));
                s.setName(rs.getString("name"));
                s.setStudentClass(rs.getString("class"));
                s.setAge(rs.getInt("age"));
                
                // Handle possible NULL for numeric fields
                s.setAge(rs.wasNull() ? 0 : rs.getInt("age"));
                
                s.setDob(rs.getString("dob"));
                s.setFatherName(rs.getString("father_name"));
                s.setMotherName(rs.getString("mother_name"));
                s.setMotherTongue(rs.getString("mother_tongue"));
                s.setNativePlace(rs.getString("native_place"));
                
                // Income - handle null safely
                double income = rs.getDouble("income");
                s.setIncome(rs.wasNull() ? 0.0 : income);
                
                s.setEmail(rs.getString("email"));
                s.setPhoneNumber(rs.getString("phone_number"));
                s.setAadharNumber(rs.getString("aadhar_number"));

                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Optional: Get single student by ID from the single table
     */
    public StudentFullProfile getStudentById(String studentId) {
        StudentFullProfile student = null;
        
        String sql = "SELECT * FROM student_table WHERE student_id = ?";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    student = new StudentFullProfile();
                    
                    student.setStudentId(rs.getString("student_id"));
                    student.setName(rs.getString("name"));
                    student.setStudentClass(rs.getString("class"));
                    student.setAge(rs.getInt("age"));
                    if (rs.wasNull()) student.setAge(0);
                    
                    student.setDob(rs.getString("dob"));
                    student.setFatherName(rs.getString("father_name"));
                    student.setMotherName(rs.getString("mother_name"));
                    student.setMotherTongue(rs.getString("mother_tongue"));
                    student.setNativePlace(rs.getString("native_place"));
                    
                    double income = rs.getDouble("income");
                    student.setIncome(rs.wasNull() ? 0.0 : income);
                    
                    student.setEmail(rs.getString("email"));
                    student.setPhoneNumber(rs.getString("phone_number"));
                    student.setAadharNumber(rs.getString("aadhar_number"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return student;
    }
}