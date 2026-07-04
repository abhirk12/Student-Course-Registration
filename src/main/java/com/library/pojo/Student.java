package com.library.pojo;

public class Student {
    private int studentId;
    private String name;
    private String address;

    public Student(int studentId, String name, String address) {
        this.studentId = studentId;
        this.name = name;
        this.address = address;
    }

    public Student(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student [ID=" + studentId + ", Name=" + name + ", Address=" + address + "]";
    }
}
