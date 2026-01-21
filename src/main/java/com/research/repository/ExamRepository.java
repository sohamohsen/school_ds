package com.research.repository;

import com.research.model.Exam;
import com.research.model.StatusEnums;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

public class ExamRepository extends BaseRepository<Exam> {

    @Override
    protected String getEntityName() {
        return "Exam";
    }

    public List<Exam> findByCourseId(int courseId) {
        return findAll().stream()
                .filter(exam -> exam.getCourse().getId() == courseId)
                .collect(Collectors.toList());
    }

    public List<Exam> findByClassroomId(int classroomId) {
        return findAll().stream()
                .filter(exam -> exam.getClassroom() != null && exam.getClassroom().getId() == classroomId)
                .collect(Collectors.toList());
    }

    public List<Exam> findByStatus(StatusEnums.ExamStatus status) {
        return findAll().stream()
                .filter(exam -> exam.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Exam> findByDate(LocalDate date) {
        return findAll().stream()
                .filter(exam -> exam.getExamDate().equals(date))
                .collect(Collectors.toList());
    }

    public boolean hasClassroomConflict(int classroomId, LocalDate date, LocalTime time) {
        return findAll().stream()
                .anyMatch(exam ->
                        exam.getClassroom() != null &&
                                exam.getClassroom().getId() == classroomId &&
                                exam.getExamDate().equals(date) &&
                                exam.getExamTime().equals(time) &&
                                exam.getStatus() != StatusEnums.ExamStatus.CANCELED);
    }
}