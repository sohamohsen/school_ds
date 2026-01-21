package com.research.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Exam extends BaseEntity {
    private Course course;
    private LocalDate examDate;
    private LocalTime examTime;
    private Classroom classroom;
    private StatusEnums.ExamStatus status;

    public Exam() {
        this.status = StatusEnums.ExamStatus.SCHEDULED;
    }

    public Exam(int id, Course course, LocalDate examDate, LocalTime examTime, Classroom classroom) {
        this.id = id;
        this.course = course;
        this.examDate = examDate;
        this.examTime = examTime;
        this.classroom = classroom;
        this.status = StatusEnums.ExamStatus.SCHEDULED;
    }

    // Getters and setters
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }

    public LocalTime getExamTime() { return examTime; }
    public void setExamTime(LocalTime examTime) { this.examTime = examTime; }

    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }

    public StatusEnums.ExamStatus getStatus() { return status; }
    public void setStatus(StatusEnums.ExamStatus status) { this.status = status; }

    @Override
    public String toString() {
        String classroomName = (classroom != null) ? classroom.getName() : "Not Assigned";
        return String.format("ID: %d, Course: %s, Date: %s, Time: %s, Classroom: %s, Status: %s",
                id, course.getName(), examDate, examTime, classroomName, status);
    }
}