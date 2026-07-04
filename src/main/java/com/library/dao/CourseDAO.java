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
import com.library.pojo.Course;
import com.library.util.DBUtil;

public class CourseDAO {
    public void addCourse(Course c) throws DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO courses(course_name, duration) VALUES (?,?)")) {
            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getDuration());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Unable to add course. Please try again.");
        }
    }

    public void updateCourse(Course c) throws CourseNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE courses SET course_name=?, duration=? WHERE course_id=?")) {
            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getDuration());
            ps.setInt(3, c.getCourseId());
            int rows = ps.executeUpdate();
            if (rows == 0) throw new CourseNotFoundException("Course ID " + c.getCourseId() + " not found.");
        } catch (SQLException e) {
            throw new DatabaseException("Unable to update course. Please try again.");
        }
    }

    public void deleteCourse(int courseId) throws CourseNotFoundException, DatabaseException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM courses WHERE course_id=?")) {
            ps.setInt(1, courseId);
            int rows = ps.executeUpdate();
            if (rows == 0) throw new CourseNotFoundException("Course ID " + courseId + " not found.");
        } catch (SQLException e) {
            throw new DatabaseException("Unable to delete course. Please try again.");
        }
    }

    public List<Course> getAllCourses() throws DatabaseException {
        List<Course> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM courses")) {
            while (rs.next()) {
                list.add(new Course(rs.getInt(1), rs.getString(2), rs.getInt(3)));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Unable to fetch courses.");
        }
        return list;
    }
}
