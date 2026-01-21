package com.research.service;

import com.research.excepion.ValidationException;

import java.util.regex.Pattern;

public class ValidationService {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[0-9. ()-]{7,25}$");

    public void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email cannot be empty");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new ValidationException("Invalid email format");
        }
    }

    public void validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new ValidationException("Phone number cannot be empty");
        }
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new ValidationException("Invalid phone number format");
        }
    }

    public void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new ValidationException("Name must be between 2 and 100 characters");
        }
    }

    public void validateId(int id) {
        if (id <= 0) {
            throw new ValidationException("ID must be positive");
        }
    }

    public void validateCapacity(int capacity) {
        if (capacity <= 0) {
            throw new ValidationException("Capacity must be positive");
        }
    }

    public void validateMaxStudents(int maxStudents) {
        if (maxStudents <= 0) {
            throw new ValidationException("Maximum students must be positive");
        }
    }

    public void validateScore(double score) {
        if (score < 0 || score > 100) {
            throw new ValidationException("Score must be between 0 and 100");
        }
    }

    public void validateDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new ValidationException("Description cannot be empty");
        }
        if (description.length() > 500) {
            throw new ValidationException("Description cannot exceed 500 characters");
        }
    }
}