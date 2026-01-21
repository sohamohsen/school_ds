package com.research.model;

public class Classroom extends BaseEntity {
    private String name;
    private int capacity;
    private StatusEnums.ClassroomStatus status;

    public Classroom() {
        this.status = StatusEnums.ClassroomStatus.AVAILABLE;
    }

    public Classroom(int id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.status = StatusEnums.ClassroomStatus.AVAILABLE;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public StatusEnums.ClassroomStatus getStatus() { return status; }
    public void setStatus(StatusEnums.ClassroomStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Capacity: %d, Status: %s",
                id, name, capacity, status);
    }
}