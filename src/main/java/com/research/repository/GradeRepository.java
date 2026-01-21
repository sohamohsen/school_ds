package com.research.repository;

import com.research.model.Grade;
import com.research.model.StatusEnums;

import java.util.List;
import java.util.stream.Collectors;

public class GradeRepository extends BaseRepository<Grade> {

    @Override
    protected String getEntityName() {
        return "Grade";
    }

    public List<Grade> findByStudentId(int studentId) {
        return findAll().stream()
                .filter(grade -> grade.getStudent().getId() == studentId)
                .collect(Collectors.toList());
    }

    public List<Grade> findByCourseId(int courseId) {
        return findAll().stream()
                .filter(grade -> grade.getCourse().getId() == courseId)
                .collect(Collectors.toList());
    }

    public List<Grade> findByStatus(StatusEnums.GradeStatus status) {
        return findAll().stream()
                .filter(grade -> grade.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Grade> findPublishedGrades() {
        return findByStatus(StatusEnums.GradeStatus.PUBLISHED);
    }

    public Grade findByStudentAndCourse(int studentId, int courseId) {
        return findAll().stream()
                .filter(grade ->
                        grade.getStudent().getId() == studentId &&
                                grade.getCourse().getId() == courseId)
                .findFirst()
                .orElse(null);
    }
}