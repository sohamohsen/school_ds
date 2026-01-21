package com.research.model;
import java.time.LocalDate;

public class Enrollment extends BaseEntity {
    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private StatusEnums.EnrollmentStatus status;

    public Enrollment() {
        this.enrollmentDate = LocalDate.now();
        this.status = StatusEnums.EnrollmentStatus.PENDING;
    }

    public Enrollment(int id, Student student, Course course) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDate.now();
        this.status = StatusEnums.EnrollmentStatus.PENDING;
    }

    // Getters and setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public StatusEnums.EnrollmentStatus getStatus() { return status; }
    public void setStatus(StatusEnums.EnrollmentStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d, Student: %s, Course: %s, Date: %s, Status: %s",
                id, student.getFullName(), course.getName(), enrollmentDate, status);
    }
}