package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Course;
import com.research.model.Enrollment;
import com.research.model.StatusEnums;
import com.research.model.Student;
import com.research.repository.CourseRepository;
import com.research.repository.EnrollmentRepository;
import com.research.repository.StudentRepository;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository repository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ValidationService validationService;

    public EnrollmentService(EnrollmentRepository repository, StudentRepository studentRepository,
                             CourseRepository courseRepository, ValidationService validationService) {
        this.repository = repository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.validationService = validationService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        validationService.validateId(studentId);
        validationService.validateId(courseId);

        Student student = studentRepository.findById(studentId);
        Course course = courseRepository.findById(courseId);

        // Business rule validations
        if (student.getStatus() != StatusEnums.StudentStatus.ACTIVE) {
            throw new BusinessRuleViolationException("Student is not active");
        }

        if (course.getStatus() != StatusEnums.CourseStatus.OPEN) {
            throw new BusinessRuleViolationException("Course is not open for enrollment");
        }

        if (repository.hasEnrollment(studentId, courseId)) {
            throw new BusinessRuleViolationException("Student is already enrolled in this course");
        }

        // Check course capacity
        int enrolledCount = repository.findApprovedEnrollmentsByCourse(courseId).size();
        if (enrolledCount >= course.getMaxStudents()) {
            throw new BusinessRuleViolationException("Course has reached maximum capacity");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(StatusEnums.EnrollmentStatus.PENDING);

        return repository.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return repository.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        validationService.validateId(studentId);
        return repository.findByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        validationService.validateId(courseId);
        return repository.findByCourseId(courseId);
    }

    public List<Enrollment> getPendingEnrollments() {
        return repository.findPendingEnrollments();
    }

    public void approveEnrollment(int enrollmentId) {
        Enrollment enrollment = repository.findById(enrollmentId);

        if (enrollment.getStatus() != StatusEnums.EnrollmentStatus.PENDING) {
            throw new BusinessRuleViolationException("Only pending enrollments can be approved");
        }

        enrollment.setStatus(StatusEnums.EnrollmentStatus.APPROVED);
        repository.update(enrollment);
    }

    public void rejectEnrollment(int enrollmentId) {
        Enrollment enrollment = repository.findById(enrollmentId);

        if (enrollment.getStatus() != StatusEnums.EnrollmentStatus.PENDING) {
            throw new BusinessRuleViolationException("Only pending enrollments can be rejected");
        }

        enrollment.setStatus(StatusEnums.EnrollmentStatus.REJECTED);
        repository.update(enrollment);
    }

    public boolean isStudentEnrolled(int studentId, int courseId) {
        return repository.hasEnrollment(studentId, courseId);
    }

    public int countApprovedEnrollments(int courseId) {
        return repository.findApprovedEnrollmentsByCourse(courseId).size();
    }
}