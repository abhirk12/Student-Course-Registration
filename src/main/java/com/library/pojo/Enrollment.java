package com.library.pojo;

//Enrollment.java
import java.sql.Date;

public class Enrollment {
 private int enrollId;
 private int studentId;
 private int courseId;
 private Date enrollmentDate;

 public Enrollment() {}
 public Enrollment(int enrollId, int studentId, int courseId, Date enrollmentDate) {
     this.enrollId = enrollId;
     this.studentId = studentId;
     this.courseId = courseId;
     this.enrollmentDate = enrollmentDate;
 }

 // Getters & Setters
 public int getEnrollId() { return enrollId; }
 public void setEnrollId(int enrollId) { this.enrollId = enrollId; }
 public int getStudentId() { return studentId; }
 public void setStudentId(int studentId) { this.studentId = studentId; }
 public int getCourseId() { return courseId; }
 public void setCourseId(int courseId) { this.courseId = courseId; }
 public Date getEnrollmentDate() { return enrollmentDate; }
 public void setEnrollmentDate(Date enrollmentDate) { this.enrollmentDate = enrollmentDate; }
}

