package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.*;
import com.research.repository.CourseRepository;
import com.research.repository.ExamRepository;
import com.research.repository.GradeRepository;
import com.research.repository.StudentRepository;

import java.util.List;

public class GradeService {
    private final GradeRepository repository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ExamRepository examRepository;
    private final ValidationService validationService;

    public GradeService(GradeRepository repository, StudentRepository studentRepository,
                        CourseRepository courseRepository, ExamRepository examRepository,
                        ValidationService validationService) {
        this.repository = repository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.examRepository = examRepository;
        this.validationService = validationService;
    }

    public Grade assignGrade(int studentId, int courseId, double score) {
        validationService.validateId(studentId);
        validationService.validateId(courseId);
        validationService.validateScore(score);

        Student student = studentRepository.findById(studentId);
        Course course = courseRepository.findById(courseId);

        // Check if grade already exists
        Grade existingGrade = repository.findByStudentAndCourse(studentId, courseId);
        if (existingGrade != null) {
            throw new BusinessRuleViolationException("Grade already exists for this student and course");
        }

        Grade grade = new Grade();
        grade.setStudent(student);
        grade.setCourse(course);
        grade.setScore(score);
        grade.setStatus(StatusEnums.GradeStatus.DRAFT);

        return repository.save(grade);
    }

    public Grade updateGrade(int gradeId, double score) {
        validationService.validateScore(score);

        Grade grade = repository.findById(gradeId);

        if (grade.getStatus() == StatusEnums.GradeStatus.PUBLISHED) {
            throw new BusinessRuleViolationException("Cannot update a published grade");
        }

        grade.setScore(score);
        return repository.update(grade);
    }

    public List<Grade> getAllGrades() {
        return repository.findAll();
    }

    public List<Grade> getGradesByStudent(int studentId) {
        validationService.validateId(studentId);
        return repository.findByStudentId(studentId);
    }

    public List<Grade> getGradesByCourse(int courseId) {
        validationService.validateId(courseId);
        return repository.findByCourseId(courseId);
    }

    public Grade getGradeById(int id) {
        return repository.findById(id);
    }

    public void publishGrade(int gradeId) {
        Grade grade = repository.findById(gradeId);

        // Check if exam is completed
        List<Exam> courseExams = examRepository.findByCourseId(grade.getCourse().getId());
        boolean hasCompletedExam = courseExams.stream()
                .anyMatch(exam -> exam.getStatus() == StatusEnums.ExamStatus.COMPLETED);

        if (!hasCompletedExam) {
            throw new BusinessRuleViolationException("Cannot publish grade before exam completion");
        }

        grade.setStatus(StatusEnums.GradeStatus.PUBLISHED);
        repository.update(grade);
    }

    public void publishAllGradesForCourse(int courseId) {
        List<Grade> courseGrades = repository.findByCourseId(courseId);

        for (Grade grade : courseGrades) {
            if (grade.getStatus() == StatusEnums.GradeStatus.DRAFT) {
                publishGrade(grade.getId());
            }
        }
    }

    public List<Grade> getPublishedGrades() {
        return repository.findPublishedGrades();
    }

    public double getStudentAverage(int studentId) {
        List<Grade> publishedGrades = repository.findByStudentId(studentId).stream()
                .filter(grade -> grade.getStatus() == StatusEnums.GradeStatus.PUBLISHED)
                .toList();

        if (publishedGrades.isEmpty()) {
            return 0.0;
        }

        double sum = publishedGrades.stream()
                .mapToDouble(Grade::getScore)
                .sum();

        return sum / publishedGrades.size();
    }
}