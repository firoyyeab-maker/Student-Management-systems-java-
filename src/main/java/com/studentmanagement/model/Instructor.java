
package com.studentmanagement.model;

public class Instructor {

    private int instructorId;
    private int userId;
    private String employeeNumber;
    private String department;

    public Instructor() {
    }

    public Instructor(int instructorId, int userId,
                      String employeeNumber, String department) {
        this.instructorId = instructorId;
        this.userId = userId;
        this.employeeNumber = employeeNumber;
        this.department = department;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
