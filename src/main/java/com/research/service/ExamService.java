package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Classroom;
import com.research.model.Course;
import com.research.model.Exam;
import com.research.model.StatusEnums;
import com.research.repository.ClassroomRepository;
import com.research.repository.CourseRepository;
import com.research.repository.EnrollmentRepository;
import com.research.repository.ExamRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ExamService {
    private final ExamRepository repository;
    private final CourseRepository courseRepository;
    private final ClassroomRepository classroomRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final ValidationService validationService;

    public ExamService(ExamRepository repository, CourseRepository courseRepository,
                       ClassroomRepository classroomRepository, EnrollmentRepository enrollmentRepository,
                       ValidationService validationService) {
        this.repository = repository;
        this.courseRepository = courseRepository;
        this.classroomRepository = classroomRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.validationService = validationService;
    }

    public Exam scheduleExam(int courseId, LocalDate examDate, LocalTime examTime,
                             int classroomId, int requiredCapacity) {
        validationService.validateId(courseId);

        if (examDate == null || examDate.isBefore(LocalDate.now())) {
            throw new BusinessRuleViolationException("Exam date must be in the future");
        }

        if (examTime == null) {
            throw new BusinessRuleViolationException("Exam time is required");
        }

        Course course = courseRepository.findById(courseId);
        Classroom classroom = classroomRepository.findById(classroomId);

        // Business rule validations
        if (classroom.getStatus() != StatusEnums.ClassroomStatus.AVAILABLE) {
            throw new BusinessRuleViolationException("Classroom is not available");
        }

        if (classroom.getCapacity() < requiredCapacity) {
            throw new BusinessRuleViolationException("Classroom capacity is insufficient");
        }

        if (repository.hasClassroomConflict(classroomId, examDate, examTime)) {
            throw new BusinessRuleViolationException("Classroom is already booked at this time");
        }

        Exam exam = new Exam();
        exam.setCourse(course);
        exam.setExamDate(examDate);
        exam.setExamTime(examTime);
        exam.setClassroom(classroom);
        exam.setStatus(StatusEnums.ExamStatus.SCHEDULED);

        return repository.save(exam);
    }

    public List<Exam> getAllExams() {
        return repository.findAll();
    }

    public List<Exam> getExamsByCourse(int courseId) {
        validationService.validateId(courseId);
        return repository.findByCourseId(courseId);
    }

    public Exam getExamById(int id) {
        return repository.findById(id);
    }

    public void cancelExam(int id) {
        Exam exam = repository.findById(id);

        if (exam.getStatus() == StatusEnums.ExamStatus.COMPLETED) {
            throw new BusinessRuleViolationException("Cannot cancel a completed exam");
        }

        exam.setStatus(StatusEnums.ExamStatus.CANCELED);
        repository.update(exam);

        // Mark classroom as available
        if (exam.getClassroom() != null) {
            exam.getClassroom().setStatus(StatusEnums.ClassroomStatus.AVAILABLE);
        }
    }

    public void completeExam(int id) {
        Exam exam = repository.findById(id);

        if (exam.getStatus() != StatusEnums.ExamStatus.SCHEDULED) {
            throw new BusinessRuleViolationException("Only scheduled exams can be completed");
        }

        exam.setStatus(StatusEnums.ExamStatus.COMPLETED);
        repository.update(exam);

        // Mark classroom as available
        if (exam.getClassroom() != null) {
            exam.getClassroom().setStatus(StatusEnums.ClassroomStatus.AVAILABLE);
        }
    }

    public void assignClassroom(int examId, int classroomId) {
        Exam exam = repository.findById(examId);
        Classroom classroom = classroomRepository.findById(classroomId);

        if (classroom.getStatus() != StatusEnums.ClassroomStatus.AVAILABLE) {
            throw new BusinessRuleViolationException("Classroom is not available");
        }

        // Check for conflicts
        if (repository.hasClassroomConflict(classroomId, exam.getExamDate(), exam.getExamTime())) {
            throw new BusinessRuleViolationException("Classroom is already booked at this time");
        }

        exam.setClassroom(classroom);
        repository.update(exam);

        // Mark classroom as occupied
        classroom.setStatus(StatusEnums.ClassroomStatus.OCCUPIED);
        classroomRepository.update(classroom);
    }

    public List<Exam> getExamsByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    public boolean canStudentTakeExam(int studentId, int examId) {
        Exam exam = repository.findById(examId);
        return enrollmentRepository.hasEnrollment(studentId, exam.getCourse().getId());
    }
}