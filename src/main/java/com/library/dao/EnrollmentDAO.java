package com.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.library.exceptions.CourseNotFoundException;
import com.library.exceptions.DatabaseException;
import com.library.exceptions.EnrollmentNotFoundException;
import com.library.exceptions.StudentNotFoundException;
import com.library.util.DBUtil;

public class EnrollmentDAO {
    public void enrollStudent(int studentId, int courseId) 
            throws StudentNotFoundException, CourseNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO enrollments(student_id, course_id, enrollment_date) VALUES (?,?,CURDATE())")) {
                ps.setInt(1, studentId);
                ps.setInt(2, courseId);
                ps.executeUpdate();
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                String msg = e.getMessage().toLowerCase();
                if (msg.contains("foreign key") && msg.contains("student_id")) {
                    throw new StudentNotFoundException("Student ID " + studentId + " does not exist.");
                } else if (msg.contains("foreign key") && msg.contains("course_id")) {
                    throw new CourseNotFoundException("Course ID " + courseId + " does not exist.");
                } else {
                    throw new DatabaseException("Unable to enroll student. Please try again.");
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Connection error while enrolling student.");
        }
    }

    public void deleteEnrollment(int enrollId) throws EnrollmentNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM enrollments WHERE enroll_id=?")) {
            ps.setInt(1, enrollId);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new EnrollmentNotFoundException("Enrollment ID " + enrollId + " not found.");
        } catch (SQLException e) {
            throw new DatabaseException("Unable to delete enrollment. Please try again.");
        }
    }

    public List<String> getEnrollments() throws DatabaseException {
        List<String> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT e.enroll_id, s.name, c.course_name, e.enrollment_date " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id = s.student_id " +
                     "JOIN courses c ON e.course_id = c.course_id")) {
            while (rs.next()) {
                list.add("EnrollID: " + rs.getInt(1) + " | " +
                         rs.getString(2) + " → " + rs.getString(3) +
                         " on " + rs.getDate(4));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Unable to fetch enrollments.");
        }
        return list;
    }
}
