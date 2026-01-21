package com.research.service;


import com.research.model.Classroom;
import com.research.model.StatusEnums;
import com.research.repository.ClassroomRepository;

import java.util.List;

public class ClassroomService {
    private final ClassroomRepository repository;
    private final ValidationService validationService;

    public ClassroomService(ClassroomRepository repository, ValidationService validationService) {
        this.repository = repository;
        this.validationService = validationService;
    }

    public Classroom addClassroom(String name, int capacity) {
        validationService.validateName(name);
        validationService.validateCapacity(capacity);

        Classroom classroom = new Classroom();
        classroom.setName(name);
        classroom.setCapacity(capacity);
        classroom.setStatus(StatusEnums.ClassroomStatus.AVAILABLE);

        return repository.save(classroom);
    }

    public List<Classroom> getAllClassrooms() {
        return repository.findAll();
    }

    public List<Classroom> getAvailableClassrooms() {
        return repository.findAvailableClassrooms();
    }

    public Classroom getClassroomById(int id) {
        return repository.findById(id);
    }

    public Classroom updateClassroom(int id, String name, Integer capacity) {
        Classroom classroom = repository.findById(id);

        if (name != null && !name.trim().isEmpty()) {
            validationService.validateName(name);
            classroom.setName(name);
        }

        if (capacity != null) {
            validationService.validateCapacity(capacity);
            classroom.setCapacity(capacity);
        }

        return repository.update(classroom);
    }

    public void markAsOccupied(int id) {
        Classroom classroom = repository.findById(id);
        classroom.setStatus(StatusEnums.ClassroomStatus.OCCUPIED);
        repository.update(classroom);
    }

    public void markAsAvailable(int id) {
        Classroom classroom = repository.findById(id);
        classroom.setStatus(StatusEnums.ClassroomStatus.AVAILABLE);
        repository.update(classroom);
    }

    public boolean isClassroomAvailable(int id) {
        Classroom classroom = repository.findById(id);
        return classroom.getStatus() == StatusEnums.ClassroomStatus.AVAILABLE;
    }

    public List<Classroom> getClassroomsWithCapacity(int minCapacity) {
        validationService.validateCapacity(minCapacity);
        return repository.findClassroomsWithCapacity(minCapacity);
    }
}