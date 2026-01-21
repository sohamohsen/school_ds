package com.research.service;

import com.research.excepion.BusinessRuleViolationException;
import com.research.model.Course;
import com.research.model.SchoolStaff;
import com.research.model.StatusEnums;
import com.research.repository.CourseRepository;
import com.research.repository.SchoolStaffRepository;

import java.util.List;

public class CourseService {
    private final CourseRepository repository;
    private final SchoolStaffRepository staffRepository;
    private final ValidationService validationService;

    public CourseService(CourseRepository repository, SchoolStaffRepository staffRepository,
                         ValidationService validationService) {
        this.repository = repository;
        this.staffRepository = staffRepository;
        this.validationService = validationService;
    }

    public Course createCourse(String name, String description, int maxStudents) {
        validationService.validateName(name);
        validationService.validateDescription(description);
        validationService.validateMaxStudents(maxStudents);

        Course course = new Course();
        course.setName(name);
        course.setDescription(description);
        course.setMaxStudents(maxStudents);
        course.setStatus(StatusEnums.CourseStatus.CLOSED);

        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public List<Course> getOpenCourses() {
        return repository.findOpenCourses();
    }

    public Course getCourseById(int id) {
        return repository.findById(id);
    }

    public Course updateCourse(int id, String name, String description, Integer maxStudents) {
        Course course = repository.findById(id);

        if (name != null && !name.trim().isEmpty()) {
            validationService.validateName(name);
            course.setName(name);
        }

        if (description != null && !description.trim().isEmpty()) {
            validationService.validateDescription(description);
            course.setDescription(description);
        }

        if (maxStudents != null) {
            validationService.validateMaxStudents(maxStudents);
            course.setMaxStudents(maxStudents);
        }

        return repository.update(course);
    }

    public void openCourse(int id) {
        Course course = repository.findById(id);
        course.setStatus(StatusEnums.CourseStatus.OPEN);
        repository.update(course);
    }

    public void closeCourse(int id) {
        Course course = repository.findById(id);
        course.setStatus(StatusEnums.CourseStatus.CLOSED);
        repository.update(course);
    }

    public void assignTeacher(int courseId, int teacherId) {
        Course course = repository.findById(courseId);
        SchoolStaff teacher = staffRepository.findById(teacherId);

        if (teacher.getRole() != StatusEnums.StaffRole.TEACHER) {
            throw new BusinessRuleViolationException("Staff member is not a teacher");
        }

        course.setTeacher(teacher);
        repository.update(course);
    }

    public List<Course> getCoursesByTeacher(int teacherId) {
        return repository.findByTeacherId(teacherId);
    }

    public boolean isCourseOpen(int id) {
        Course course = repository.findById(id);
        return course.getStatus() == StatusEnums.CourseStatus.OPEN;
    }
}