
package com.studentmanagement.model;

public class Student {

    private int studentId;
    private int userId;
    private String studentNumber;
    private String department;
    private int academicYear;

    public Student() {
    }

    public Student(int studentId, int userId,
                   String studentNumber, String department,
                   int academicYear) {
        this.studentId = studentId;
        this.userId = userId;
        this.studentNumber = studentNumber;
        this.department = department;
        this.academicYear = academicYear;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }
}
