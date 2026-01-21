package com.research.model;

import java.time.LocalDate;

public class Student extends BaseEntity {
    private String fullName;
    private String email;
    private String phone;
    private StatusEnums.StudentStatus status;
    private LocalDate enrollmentDate;

    public Student() {
        this.status = StatusEnums.StudentStatus.ACTIVE;
        this.enrollmentDate = LocalDate.now();
    }

    public Student(int id, String fullName, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.status = StatusEnums.StudentStatus.ACTIVE;
        this.enrollmentDate = LocalDate.now();
    }

    // Getters and setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public StatusEnums.StudentStatus getStatus() { return status; }
    public void setStatus(StatusEnums.StudentStatus status) { this.status = status; }

    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Email: %s, Phone: %s, Status: %s, Enrolled: %s",
                id, fullName, email, phone, status, enrollmentDate);
    }

    public int getId() {
        return id;
    }
}