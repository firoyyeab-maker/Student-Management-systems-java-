
package com.studentmanagement.model;

public class CourseAssignment {

    private int assignmentId;
    private int courseId;
    private int instructorId;
    private int academicYear;
    private int semester;

    public CourseAssignment() {
    }

    public CourseAssignment(int assignmentId, int courseId,
                            int instructorId, int academicYear,
                            int semester) {
        this.assignmentId = assignmentId;
        this.courseId = courseId;
        this.instructorId = instructorId;
        this.academicYear = academicYear;
        this.semester = semester;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }
}
