package com.research;

import com.research.model.StatusEnums;
import com.research.repository.*;
import com.research.service.*;
import com.research.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting School Management System...\n");

        // Initialize all components
        StudentRepository studentRepository = new StudentRepository();
        SchoolStaffRepository staffRepository = new SchoolStaffRepository();
        CourseRepository courseRepository = new CourseRepository();
        ClassroomRepository classroomRepository = new ClassroomRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();
        ExamRepository examRepository = new ExamRepository();
        GradeRepository gradeRepository = new GradeRepository();

        ValidationService validationService = new ValidationService();

        StudentService studentService = new StudentService(studentRepository, validationService);
        SchoolStaffService staffService = new SchoolStaffService(staffRepository, validationService);
        CourseService courseService = new CourseService(courseRepository, staffRepository, validationService);
        ClassroomService classroomService = new ClassroomService(classroomRepository, validationService);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository,
                studentRepository, courseRepository, validationService);
        ExamService examService = new ExamService(examRepository, courseRepository,
                classroomRepository, enrollmentRepository, validationService);
        GradeService gradeService = new GradeService(gradeRepository, studentRepository,
                courseRepository, examRepository, validationService);

        ConsoleUI consoleUI = new ConsoleUI(studentService, staffService, courseService,
                classroomService, enrollmentService, examService, gradeService, validationService);

        // Quick sample data setup
        setupQuickSampleData(staffService, studentService, courseService, classroomService);

        consoleUI.start();
    }

    private static void setupQuickSampleData(SchoolStaffService staffService,
                                             StudentService studentService,
                                             CourseService courseService,
                                             ClassroomService classroomService) {
        try {
            // Basic admin for testing
            staffService.addStaff("System Admin", StatusEnums.StaffRole.ADMIN,
                    "admin@school.edu", "555-0000");

            // One teacher
            staffService.addStaff("Test Teacher", StatusEnums.StaffRole.TEACHER,
                    "teacher@school.edu", "555-1111");

            // Two students
            studentService.addStudent("Test Student 1", "student1@school.edu", "555-2222");
            studentService.addStudent("Test Student 2", "student2@school.edu", "555-3333");

            // One course
            courseService.createCourse("Sample Course", "This is a sample course for testing", 30);
            courseService.openCourse(1);
            courseService.assignTeacher(1, 2); // Assign teacher to course

            // One classroom
            classroomService.addClassroom("Sample Room", 30);

            System.out.println("✓ Sample data created:");
            System.out.println("  Admin: ID 1, Teacher: ID 2, Students: ID 1-2");
            System.out.println("  Course: ID 1, Classroom: ID 1\n");

        } catch (Exception e) {
            System.out.println("Note: Sample data setup failed, starting with empty system.");
        }
    }
}