package com.research.model;


public class SchoolStaff extends BaseEntity {
    private String fullName;
    private StatusEnums.StaffRole role;
    private String email;
    private String phone;

    public SchoolStaff() {}

    public SchoolStaff(int id, String fullName, StatusEnums.StaffRole role, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.role = role;
        this.email = email;
        this.phone = phone;
    }

    // Getters and setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public StatusEnums.StaffRole getRole() { return role; }
    public void setRole(StatusEnums.StaffRole role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Role: %s, Email: %s, Phone: %s",
                id, fullName, role, email, phone);
    }
}