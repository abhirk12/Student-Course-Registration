package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.library.exceptions.DatabaseException;
import com.library.exceptions.StudentNotFoundException;
import com.library.pojo.Student;
import com.library.util.DBUtil;

public class StudentDAO {
    public void addStudent(Student s) throws DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, address) VALUES (?,?)")) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getAddress());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Unable to add student. Please try again.");
        }
    }

    public void updateStudent(Student s) throws StudentNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE students SET name=?, address=? WHERE student_id=?")) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getAddress());
            ps.setInt(3, s.getStudentId());
            int rows = ps.executeUpdate();
            if (rows == 0) throw new StudentNotFoundException("Student ID " + s.getStudentId() + " not found.");
        } catch (SQLException e) {
            throw new DatabaseException("Unable to update student. Please try again.");
        }
    }

    public void deleteStudent(int studentId) throws StudentNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE student_id=?")) {
            ps.setInt(1, studentId);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new StudentNotFoundException("Student ID " + studentId + " not found.");
        } catch (SQLException e) {
            throw new DatabaseException("Unable to delete student. Please try again.");
        }
    }

    public List<Student> getAllStudents() throws DatabaseException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Unable to fetch students.");
        }
        return list;
    }
}
