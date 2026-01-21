package com.research.model;

import com.research.model.BaseEntity;
import com.research.model.Student;

public class Grade extends BaseEntity {
    private Student student;
    private Course course;
    private double score;
    private StatusEnums.GradeLetter gradeLetter;
    private StatusEnums.GradeStatus status;

    public Grade() {
        this.status = StatusEnums.GradeStatus.DRAFT;
    }

    public Grade(int id, Student student, Course course, double score) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.score = score;
        this.gradeLetter = StatusEnums.GradeLetter.fromScore(score);
        this.status = StatusEnums.GradeStatus.DRAFT;
    }

    // Getters and setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public double getScore() { return score; }
    public void setScore(double score) {
        this.score = score;
        this.gradeLetter = StatusEnums.GradeLetter.fromScore(score);
    }

    public StatusEnums.GradeLetter getGradeLetter() { return gradeLetter; }
    public void setGradeLetter(StatusEnums.GradeLetter gradeLetter) { this.gradeLetter = gradeLetter; }

    public StatusEnums.GradeStatus getStatus() { return status; }
    public void setStatus(StatusEnums.GradeStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d, Student: %s, Course: %s, Score: %.2f, Grade: %s, Status: %s",
                id, student.getFullName(), course.getName(), score, gradeLetter, status);
    }
}