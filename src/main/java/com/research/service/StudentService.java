package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.StatusEnums;
import com.research.model.Student;
import com.research.repository.StudentRepository;

import java.util.List;

public class StudentService {
    private final StudentRepository repository;
    private final ValidationService validationService;

    public StudentService(StudentRepository repository, ValidationService validationService) {
        this.repository = repository;
        this.validationService = validationService;
    }

    public Student addStudent(String fullName, String email, String phone) {
        validationService.validateName(fullName);
        validationService.validateEmail(email);
        validationService.validatePhone(phone);

        if (repository.emailExists(email)) {
            throw new BusinessRuleViolationException("Email already exists");
        }

        Student student = new Student();
        student.setFullName(fullName);
        student.setEmail(email);
        student.setPhone(phone);
        student.setStatus(StatusEnums.StudentStatus.ACTIVE);

        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public List<Student> getActiveStudents() {
        return repository.findActiveStudents();
    }

    public Student getStudentById(int id) {
        return repository.findById(id);
    }

    public Student updateStudent(int id, String fullName, String email, String phone) {
        Student student = repository.findById(id);

        if (fullName != null && !fullName.trim().isEmpty()) {
            validationService.validateName(fullName);
            student.setFullName(fullName);
        }

        if (email != null && !email.trim().isEmpty()) {
            validationService.validateEmail(email);
            if (!email.equalsIgnoreCase(student.getEmail()) && repository.emailExists(email)) {
                throw new BusinessRuleViolationException("Email already exists");
            }
            student.setEmail(email);
        }

        if (phone != null && !phone.trim().isEmpty()) {
            validationService.validatePhone(phone);
            student.setPhone(phone);
        }

        return repository.update(student);
    }

    public void suspendStudent(int id) {
        Student student = repository.findById(id);
        student.setStatus(StatusEnums.StudentStatus.SUSPENDED);
        repository.update(student);
    }

    public void activateStudent(int id) {
        Student student = repository.findById(id);
        student.setStatus(StatusEnums.StudentStatus.ACTIVE);
        repository.update(student);
    }

    public void deleteStudent(int id) {
        repository.delete(id);
    }

    public boolean isStudentActive(int id) {
        Student student = repository.findById(id);
        return student.getStatus() == StatusEnums.StudentStatus.ACTIVE;
    }
}