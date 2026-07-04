package com.library.service;

import java.util.List;

import com.library.dao.CourseDAO;
import com.library.dao.EnrollmentDAO;
import com.library.dao.StudentDAO;
import com.library.exceptions.CourseNotFoundException;
import com.library.exceptions.DatabaseException;
import com.library.exceptions.EnrollmentNotFoundException;
import com.library.exceptions.StudentNotFoundException;
import com.library.pojo.Course;
import com.library.pojo.Student;

public class RegistrationService {
    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    // Student operations
    public void registerStudent(Student s) throws DatabaseException {
        studentDAO.addStudent(s);
    }

    public void updateStudent(Student s) throws StudentNotFoundException, DatabaseException {
        studentDAO.updateStudent(s);
    }

    public void deleteStudent(int studentId) throws StudentNotFoundException, DatabaseException {
        studentDAO.deleteStudent(studentId);
    }

    public List<Student> listStudents() throws DatabaseException {
        return studentDAO.getAllStudents();
    }

    // Course operations
    public void addCourse(Course c) throws DatabaseException {
        courseDAO.addCourse(c);
    }

    public void updateCourse(Course c) throws CourseNotFoundException, DatabaseException {
        courseDAO.updateCourse(c);
    }

    public void deleteCourse(int courseId) throws CourseNotFoundException, DatabaseException {
        courseDAO.deleteCourse(courseId);
    }

    public List<Course> listCourses() throws DatabaseException {
        return courseDAO.getAllCourses();
    }

    // Enrollment operations
    public void enroll(int studentId, int courseId) 
            throws StudentNotFoundException, CourseNotFoundException, DatabaseException {
        enrollmentDAO.enrollStudent(studentId, courseId);
    }

    public void unenroll(int enrollId) throws EnrollmentNotFoundException, DatabaseException {
        enrollmentDAO.deleteEnrollment(enrollId);
    }

    public List<String> listEnrollments() throws DatabaseException {
        return enrollmentDAO.getEnrollments();
    }
}
