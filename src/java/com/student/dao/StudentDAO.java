package com.student.dao;

import com.student.model.Student;
import com.student.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setMatricNo(rs.getString("matric_no"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setProgram(rs.getString("program"));

                students.add(student);
            }
        }

        return students;
    }
    
    public void addStudent(Student student) throws SQLException {
        
        String sql = "INSERT INTO students (matric_no, name, email, program) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getMatricNo());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getProgram());
            stmt.executeUpdate();
        }
    }
}