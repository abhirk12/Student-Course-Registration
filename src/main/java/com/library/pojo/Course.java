package com.library.pojo;

//Course.java
public class Course {
 private int courseId;
 private String courseName;
 private int duration;

 public Course() {}
 public Course(int courseId, String courseName, int duration) {
     this.courseId = courseId;
     this.courseName = courseName;
     this.duration = duration;
 }

 // Getters & Setters
 public int getCourseId() { return courseId; }
 public void setCourseId(int courseId) { this.courseId = courseId; }
 public String getCourseName() { return courseName; }
 public void setCourseName(String courseName) { this.courseName = courseName; }
 public int getDuration() { return duration; }
 public void setDuration(int duration) { this.duration = duration; }

 @Override
 public String toString() {
     return courseId + " - " + courseName + " (" + duration + " months)";
 }
}

