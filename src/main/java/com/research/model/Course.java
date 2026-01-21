package com.research.model;

public class Course extends BaseEntity {
    private String name;
    private String description;
    private SchoolStaff teacher;
    private int maxStudents;
    private StatusEnums.CourseStatus status;

    public Course() {
        this.status = StatusEnums.CourseStatus.CLOSED;
    }

    public Course(int id, String name, String description, int maxStudents) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.maxStudents = maxStudents;
        this.status = StatusEnums.CourseStatus.CLOSED;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public SchoolStaff getTeacher() { return teacher; }
    public void setTeacher(SchoolStaff teacher) { this.teacher = teacher; }

    public int getMaxStudents() { return maxStudents; }
    public void setMaxStudents(int maxStudents) { this.maxStudents = maxStudents; }

    public StatusEnums.CourseStatus getStatus() { return status; }
    public void setStatus(StatusEnums.CourseStatus status) { this.status = status; }

    @Override
    public String toString() {
        String teacherName = (teacher != null) ? teacher.getFullName() : "Not Assigned";
        return String.format("ID: %d, Name: %s, Description: %s, Teacher: %s, Max Students: %d, Status: %s",
                id, name, description, teacherName, maxStudents, status);
    }
}