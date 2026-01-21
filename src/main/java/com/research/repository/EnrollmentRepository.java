package com.research.repository;

import com.research.model.Enrollment;
import com.research.model.StatusEnums;

import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentRepository extends BaseRepository<Enrollment> {

    @Override
    protected String getEntityName() {
        return "Enrollment";
    }

    public List<Enrollment> findByStudentId(int studentId) {
        return findAll().stream()
                .filter(enrollment -> enrollment.getStudent().getId() == studentId)
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByCourseId(int courseId) {
        return findAll().stream()
                .filter(enrollment -> enrollment.getCourse().getId() == courseId)
                .collect(Collectors.toList());
    }

    public List<Enrollment> findByStatus(StatusEnums.EnrollmentStatus status) {
        return findAll().stream()
                .filter(enrollment -> enrollment.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Enrollment> findPendingEnrollments() {
        return findByStatus(StatusEnums.EnrollmentStatus.PENDING);
    }

    public List<Enrollment> findApprovedEnrollmentsByCourse(int courseId) {
        return findByCourseId(courseId).stream()
                .filter(enrollment -> enrollment.getStatus() == StatusEnums.EnrollmentStatus.APPROVED)
                .collect(Collectors.toList());
    }

    public boolean hasEnrollment(int studentId, int courseId) {
        return findAll().stream()
                .anyMatch(enrollment ->
                        enrollment.getStudent().getId() == studentId &&
                                enrollment.getCourse().getId() == courseId);
    }
}