package com.research.repository;

import com.research.model.Course;
import com.research.model.StatusEnums;

import java.util.List;
import java.util.stream.Collectors;

public class CourseRepository extends BaseRepository<Course> {

    @Override
    protected String getEntityName() {
        return "Course";
    }

    public List<Course> findByStatus(StatusEnums.CourseStatus status) {
        return findAll().stream()
                .filter(course -> course.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Course> findOpenCourses() {
        return findByStatus(StatusEnums.CourseStatus.OPEN);
    }

    public List<Course> findByTeacherId(int teacherId) {
        return findAll().stream()
                .filter(course -> course.getTeacher() != null && course.getTeacher().getId() == teacherId)
                .collect(Collectors.toList());
    }
}