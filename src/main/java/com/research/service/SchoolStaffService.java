package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.SchoolStaff;
import com.research.model.StatusEnums;
import com.research.repository.SchoolStaffRepository;

import java.util.List;

public class SchoolStaffService {
    private final SchoolStaffRepository repository;
    private final ValidationService validationService;

    public SchoolStaffService(SchoolStaffRepository repository, ValidationService validationService) {
        this.repository = repository;
        this.validationService = validationService;
    }

    public SchoolStaff addStaff(String fullName, StatusEnums.StaffRole role,
                                String email, String phone) {
        validationService.validateName(fullName);
        validationService.validateEmail(email);
        validationService.validatePhone(phone);

        if (repository.emailExists(email)) {
            throw new BusinessRuleViolationException("Email already exists");
        }

        SchoolStaff staff = new SchoolStaff();
        staff.setFullName(fullName);
        staff.setRole(role);
        staff.setEmail(email);
        staff.setPhone(phone);

        return repository.save(staff);
    }

    public List<SchoolStaff> getAllStaff() {
        return repository.findAll();
    }

    public List<SchoolStaff> getTeachers() {
        return repository.findTeachers();
    }

    public SchoolStaff getStaffById(int id) {
        return repository.findById(id);
    }

    public SchoolStaff updateStaff(int id, String fullName, String email, String phone) {
        SchoolStaff staff = repository.findById(id);

        if (fullName != null && !fullName.trim().isEmpty()) {
            validationService.validateName(fullName);
            staff.setFullName(fullName);
        }

        if (email != null && !email.trim().isEmpty()) {
            validationService.validateEmail(email);
            if (!email.equalsIgnoreCase(staff.getEmail()) && repository.emailExists(email)) {
                throw new BusinessRuleViolationException("Email already exists");
            }
            staff.setEmail(email);
        }

        if (phone != null && !phone.trim().isEmpty()) {
            validationService.validatePhone(phone);
            staff.setPhone(phone);
        }

        return repository.update(staff);
    }

    public void deleteStaff(int id) {
        repository.delete(id);
    }
}