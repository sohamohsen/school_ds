package com.research.repository;

import com.research.model.StatusEnums;
import com.research.model.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentRepository extends BaseRepository<Student> {

    @Override
    protected String getEntityName() {
        return "Student";
    }

    public List<Student> findByStatus(StatusEnums.StudentStatus status) {
        return findAll().stream()
                .filter(student -> student.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Student> findActiveStudents() {
        return findByStatus(StatusEnums.StudentStatus.ACTIVE);
    }

    public boolean emailExists(String email) {
        return findAll().stream()
                .anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
    }
}