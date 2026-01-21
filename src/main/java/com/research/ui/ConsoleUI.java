package com.research.ui;

import com.research.model.StatusEnums;
import com.research.service.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    private final StudentService studentService;
    private final SchoolStaffService staffService;
    private final CourseService courseService;
    private final ClassroomService classroomService;
    private final EnrollmentService enrollmentService;
    private final ExamService examService;
    private final GradeService gradeService;
    private final ValidationService validationService;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public ConsoleUI(StudentService studentService, SchoolStaffService staffService,
                     CourseService courseService, ClassroomService classroomService,
                     EnrollmentService enrollmentService, ExamService examService,
                     GradeService gradeService, ValidationService validationService) {
        this.scanner = new Scanner(System.in);
        this.studentService = studentService;
        this.staffService = staffService;
        this.courseService = courseService;
        this.classroomService = classroomService;
        this.enrollmentService = enrollmentService;
        this.examService = examService;
        this.gradeService = gradeService;
        this.validationService = validationService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            clearScreen();
            System.out.println("=== SCHOOL MANAGEMENT SYSTEM ===");
            System.out.println("1. Administrator");
            System.out.println("2. Teacher");
            System.out.println("3. Student");
            System.out.println("4. Exit");
            System.out.print("Select role: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> adminMenu();
                    case 2 -> teacherMenu();
                    case 3 -> studentMenu();
                    case 4 -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> {
                        System.out.println("Invalid choice. Please try again.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void adminMenu() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== ADMINISTRATOR MENU ===");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Course Management");
            System.out.println("4. Classroom Management");
            System.out.println("5. Enrollment Management");
            System.out.println("6. Exam Management");
            System.out.println("7. Grade Management");
            System.out.println("8. Return to Main Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> studentManagement();
                    case 2 -> teacherManagement();
                    case 3 -> courseManagement();
                    case 4 -> classroomManagement();
                    case 5 -> enrollmentManagement();
                    case 6 -> examManagement();
                    case 7 -> gradeManagement();
                    case 8 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void teacherMenu() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== TEACHER MENU ===");
            System.out.println("1. View My Courses");
            System.out.println("2. View Course Enrollments");
            System.out.println("3. Schedule Exam");
            System.out.println("4. Assign Grades");
            System.out.println("5. View Exam Results");
            System.out.println("6. Return to Main Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> viewTeacherCourses();
                    case 2 -> viewCourseEnrollmentsForTeacher();
                    case 3 -> scheduleExam();
                    case 4 -> assignGrades();
                    case 5 -> viewExamResults();
                    case 6 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void studentMenu() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== STUDENT MENU ===");
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. View My Enrollments");
            System.out.println("4. View Timetable");
            System.out.println("5. View My Grades");
            System.out.println("6. Return to Main Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> viewAvailableCourses();
                    case 2 -> enrollInCourse();
                    case 3 -> viewStudentEnrollments();
                    case 4 -> viewTimetable();
                    case 5 -> viewMyGrades();
                    case 6 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    // Student Management Methods
    private void studentManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Suspend/Activate Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> toggleStudentStatus();
                    case 6 -> deleteStudent();
                    case 7 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void addStudent() {
        clearScreen();
        System.out.println("=== ADD STUDENT ===");

        System.out.print("Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        try {
            var student = studentService.addStudent(name, email, phone);
            System.out.println("Student added successfully! ID: " + student.getId());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllStudents() {
        clearScreen();
        System.out.println("=== ALL STUDENTS ===");

        var students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void searchStudent() {
        clearScreen();
        System.out.println("=== SEARCH STUDENT ===");

        System.out.print("Enter Student ID: ");
        try {
            int id = getIntInput();
            var student = studentService.getStudentById(id);
            System.out.println(student);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void updateStudent() {
        clearScreen();
        System.out.println("=== UPDATE STUDENT ===");

        System.out.print("Enter Student ID: ");
        try {
            int id = getIntInput();

            System.out.print("New Full Name (leave empty to keep current): ");
            String name = scanner.nextLine();

            System.out.print("New Email (leave empty to keep current): ");
            String email = scanner.nextLine();

            System.out.print("New Phone (leave empty to keep current): ");
            String phone = scanner.nextLine();

            var student = studentService.updateStudent(id, name, email, phone);
            System.out.println("Student updated successfully!");
            System.out.println(student);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void toggleStudentStatus() {
        clearScreen();
        System.out.println("=== TOGGLE STUDENT STATUS ===");

        System.out.print("Enter Student ID: ");
        try {
            int id = getIntInput();
            var student = studentService.getStudentById(id);

            System.out.println("Current status: " + student.getStatus());
            System.out.println("1. Suspend Student");
            System.out.println("2. Activate Student");
            System.out.println("3. Cancel");
            System.out.print("Select option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> {
                    studentService.suspendStudent(id);
                    System.out.println("Student suspended successfully!");
                }
                case 2 -> {
                    studentService.activateStudent(id);
                    System.out.println("Student activated successfully!");
                }
                case 3 -> System.out.println("Operation cancelled.");
                default -> System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void deleteStudent() {
        clearScreen();
        System.out.println("=== DELETE STUDENT ===");

        System.out.print("Enter Student ID: ");
        try {
            int id = getIntInput();

            System.out.print("Are you sure you want to delete student " + id + "? (y/n): ");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                studentService.deleteStudent(id);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Operation cancelled.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Teacher Management Methods
    private void teacherManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== TEACHER MANAGEMENT ===");
            System.out.println("1. Add Teacher");
            System.out.println("2. View All Teachers");
            System.out.println("3. Update Teacher");
            System.out.println("4. Assign Teacher to Course");
            System.out.println("5. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> addTeacher();
                    case 2 -> viewAllTeachers();
                    case 3 -> updateTeacher();
                    case 4 -> assignTeacherToCourse();
                    case 5 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void addTeacher() {
        clearScreen();
        System.out.println("=== ADD TEACHER ===");

        System.out.print("Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        try {
            var teacher = staffService.addStaff(name, StatusEnums.StaffRole.TEACHER, email, phone);
            System.out.println("Teacher added successfully! ID: " + teacher.getId());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllTeachers() {
        clearScreen();
        System.out.println("=== ALL TEACHERS ===");

        var teachers = staffService.getTeachers();
        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
        } else {
            teachers.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void updateTeacher() {
        clearScreen();
        System.out.println("=== UPDATE TEACHER ===");

        System.out.print("Enter Teacher ID: ");
        try {
            int id = getIntInput();

            System.out.print("New Full Name (leave empty to keep current): ");
            String name = scanner.nextLine();

            System.out.print("New Email (leave empty to keep current): ");
            String email = scanner.nextLine();

            System.out.print("New Phone (leave empty to keep current): ");
            String phone = scanner.nextLine();

            var teacher = staffService.updateStaff(id, name, email, phone);
            System.out.println("Teacher updated successfully!");
            System.out.println(teacher);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void assignTeacherToCourse() {
        clearScreen();
        System.out.println("=== ASSIGN TEACHER TO COURSE ===");

        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();

        System.out.print("Enter Teacher ID: ");
        int teacherId = getIntInput();

        try {
            courseService.assignTeacher(courseId, teacherId);
            System.out.println("Teacher assigned to course successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Course Management Methods
    private void courseManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== COURSE MANAGEMENT ===");
            System.out.println("1. Create Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Update Course");
            System.out.println("4. Open/Close Course");
            System.out.println("5. View Enrolled Students");
            System.out.println("6. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> createCourse();
                    case 2 -> viewAllCourses();
                    case 3 -> updateCourse();
                    case 4 -> toggleCourseStatus();
                    case 5 -> viewCourseEnrollmentsForAdmin();
                    case 6 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void createCourse() {
        clearScreen();
        System.out.println("=== CREATE COURSE ===");

        System.out.print("Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Maximum Students: ");
        int maxStudents = getIntInput();

        try {
            var course = courseService.createCourse(name, description, maxStudents);
            System.out.println("Course created successfully! ID: " + course.getId());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllCourses() {
        clearScreen();
        System.out.println("=== ALL COURSES ===");

        var courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            courses.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void updateCourse() {
        clearScreen();
        System.out.println("=== UPDATE COURSE ===");

        System.out.print("Enter Course ID: ");
        try {
            int id = getIntInput();

            System.out.print("New Course Name (leave empty to keep current): ");
            String name = scanner.nextLine();

            System.out.print("New Description (leave empty to keep current): ");
            String description = scanner.nextLine();

            System.out.print("New Max Students (enter 0 to keep current): ");
            int maxStudents = getIntInput();

            var course = courseService.updateCourse(id, name, description, maxStudents == 0 ? null : maxStudents);
            System.out.println("Course updated successfully!");
            System.out.println(course);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void toggleCourseStatus() {
        clearScreen();
        System.out.println("=== OPEN/CLOSE COURSE ===");

        System.out.print("Enter Course ID: ");
        try {
            int id = getIntInput();
            var course = courseService.getCourseById(id);

            System.out.println("Current status: " + course.getStatus());
            System.out.println("1. Open Course");
            System.out.println("2. Close Course");
            System.out.println("3. Cancel");
            System.out.print("Select option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> {
                    courseService.openCourse(id);
                    System.out.println("Course opened successfully!");
                }
                case 2 -> {
                    courseService.closeCourse(id);
                    System.out.println("Course closed successfully!");
                }
                case 3 -> System.out.println("Operation cancelled.");
                default -> System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewCourseEnrollmentsForAdmin() {
        clearScreen();
        System.out.println("=== COURSE ENROLLMENTS ===");

        System.out.print("Enter Course ID: ");
        try {
            int courseId = getIntInput();
            var enrollments = enrollmentService.getEnrollmentsByCourse(courseId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this course.");
            } else {
                System.out.println("Enrollments for Course: " + courseService.getCourseById(courseId).getName());
                enrollments.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Classroom Management Methods
    private void classroomManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== CLASSROOM MANAGEMENT ===");
            System.out.println("1. Add Classroom");
            System.out.println("2. View All Classrooms");
            System.out.println("3. Check Availability");
            System.out.println("4. Update Classroom");
            System.out.println("5. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> addClassroom();
                    case 2 -> viewAllClassrooms();
                    case 3 -> checkClassroomAvailability();
                    case 4 -> updateClassroom();
                    case 5 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void addClassroom() {
        clearScreen();
        System.out.println("=== ADD CLASSROOM ===");

        System.out.print("Classroom Name: ");
        String name = scanner.nextLine();

        System.out.print("Capacity: ");
        int capacity = getIntInput();

        try {
            var classroom = classroomService.addClassroom(name, capacity);
            System.out.println("Classroom added successfully! ID: " + classroom.getId());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllClassrooms() {
        clearScreen();
        System.out.println("=== ALL CLASSROOMS ===");

        var classrooms = classroomService.getAllClassrooms();
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms found.");
        } else {
            classrooms.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void checkClassroomAvailability() {
        clearScreen();
        System.out.println("=== CHECK CLASSROOM AVAILABILITY ===");

        var availableClassrooms = classroomService.getAvailableClassrooms();
        if (availableClassrooms.isEmpty()) {
            System.out.println("No available classrooms.");
        } else {
            System.out.println("Available Classrooms:");
            availableClassrooms.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void updateClassroom() {
        clearScreen();
        System.out.println("=== UPDATE CLASSROOM ===");

        System.out.print("Enter Classroom ID: ");
        try {
            int id = getIntInput();

            System.out.print("New Classroom Name (leave empty to keep current): ");
            String name = scanner.nextLine();

            System.out.print("New Capacity (enter 0 to keep current): ");
            int capacity = getIntInput();

            var classroom = classroomService.updateClassroom(id, name, capacity == 0 ? null : capacity);
            System.out.println("Classroom updated successfully!");
            System.out.println(classroom);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Enrollment Management Methods
    private void enrollmentManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== ENROLLMENT MANAGEMENT ===");
            System.out.println("1. View Pending Enrollments");
            System.out.println("2. Approve Enrollment");
            System.out.println("3. Reject Enrollment");
            System.out.println("4. View All Enrollments");
            System.out.println("5. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> viewPendingEnrollments();
                    case 2 -> approveEnrollment();
                    case 3 -> rejectEnrollment();
                    case 4 -> viewAllEnrollments();
                    case 5 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void viewPendingEnrollments() {
        clearScreen();
        System.out.println("=== PENDING ENROLLMENTS ===");

        var enrollments = enrollmentService.getPendingEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No pending enrollments.");
        } else {
            enrollments.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void approveEnrollment() {
        clearScreen();
        System.out.println("=== APPROVE ENROLLMENT ===");

        System.out.print("Enter Enrollment ID: ");
        try {
            int id = getIntInput();
            enrollmentService.approveEnrollment(id);
            System.out.println("Enrollment approved successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void rejectEnrollment() {
        clearScreen();
        System.out.println("=== REJECT ENROLLMENT ===");

        System.out.print("Enter Enrollment ID: ");
        try {
            int id = getIntInput();
            enrollmentService.rejectEnrollment(id);
            System.out.println("Enrollment rejected successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllEnrollments() {
        clearScreen();
        System.out.println("=== ALL ENROLLMENTS ===");

        var enrollments = enrollmentService.getAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            enrollments.forEach(System.out::println);
        }

        waitForEnter();
    }

    // Exam Management Methods
    private void examManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== EXAM MANAGEMENT ===");
            System.out.println("1. Schedule Exam");
            System.out.println("2. View All Exams");
            System.out.println("3. Cancel Exam");
            System.out.println("4. Assign Classroom to Exam");
            System.out.println("5. Complete Exam");
            System.out.println("6. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> scheduleExam();
                    case 2 -> viewAllExams();
                    case 3 -> cancelExam();
                    case 4 -> assignClassroomToExam();
                    case 5 -> completeExam();
                    case 6 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void scheduleExam() {
        clearScreen();
        System.out.println("=== SCHEDULE EXAM ===");

        System.out.print("Course ID: ");
        int courseId = getIntInput();

        System.out.print("Exam Date (yyyy-MM-dd): ");
        LocalDate examDate = getDateInput();

        System.out.print("Exam Time (HH:mm): ");
        LocalTime examTime = getTimeInput();

        System.out.print("Classroom ID: ");
        int classroomId = getIntInput();

        System.out.print("Required Capacity: ");
        int requiredCapacity = getIntInput();

        try {
            var exam = examService.scheduleExam(courseId, examDate, examTime, classroomId, requiredCapacity);
            System.out.println("Exam scheduled successfully! ID: " + exam.getId());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllExams() {
        clearScreen();
        System.out.println("=== ALL EXAMS ===");

        var exams = examService.getAllExams();
        if (exams.isEmpty()) {
            System.out.println("No exams found.");
        } else {
            exams.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void cancelExam() {
        clearScreen();
        System.out.println("=== CANCEL EXAM ===");

        System.out.print("Enter Exam ID: ");
        try {
            int id = getIntInput();
            examService.cancelExam(id);
            System.out.println("Exam canceled successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void assignClassroomToExam() {
        clearScreen();
        System.out.println("=== ASSIGN CLASSROOM TO EXAM ===");

        System.out.print("Enter Exam ID: ");
        int examId = getIntInput();

        System.out.print("Enter Classroom ID: ");
        int classroomId = getIntInput();

        try {
            examService.assignClassroom(examId, classroomId);
            System.out.println("Classroom assigned to exam successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void completeExam() {
        clearScreen();
        System.out.println("=== COMPLETE EXAM ===");

        System.out.print("Enter Exam ID: ");
        try {
            int id = getIntInput();
            examService.completeExam(id);
            System.out.println("Exam marked as completed!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Grade Management Methods
    private void gradeManagement() {
        boolean inMenu = true;

        while (inMenu) {
            clearScreen();
            System.out.println("=== GRADE MANAGEMENT ===");
            System.out.println("1. Assign Grade");
            System.out.println("2. View All Grades");
            System.out.println("3. Publish Grades");
            System.out.println("4. View Student Grades");
            System.out.println("5. Update Grade");
            System.out.println("6. Return to Admin Menu");
            System.out.print("Select option: ");

            try {
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> assignGrade();
                    case 2 -> viewAllGrades();
                    case 3 -> publishGrades();
                    case 4 -> viewStudentGradesForAdmin();
                    case 5 -> updateGrade();
                    case 6 -> inMenu = false;
                    default -> {
                        System.out.println("Invalid choice.");
                        waitForEnter();
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                waitForEnter();
            }
        }
    }

    private void assignGrade() {
        clearScreen();
        System.out.println("=== ASSIGN GRADE ===");

        System.out.print("Student ID: ");
        int studentId = getIntInput();

        System.out.print("Course ID: ");
        int courseId = getIntInput();

        System.out.print("Score (0-100): ");
        double score = getDoubleInput();

        try {
            var grade = gradeService.assignGrade(studentId, courseId, score);
            System.out.println("Grade assigned successfully! ID: " + grade.getId());
            System.out.println("Grade Letter: " + grade.getGradeLetter());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewAllGrades() {
        clearScreen();
        System.out.println("=== ALL GRADES ===");

        var grades = gradeService.getAllGrades();
        if (grades.isEmpty()) {
            System.out.println("No grades found.");
        } else {
            grades.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void publishGrades() {
        clearScreen();
        System.out.println("=== PUBLISH GRADES ===");

        System.out.print("Enter Course ID to publish grades for: ");
        int courseId = getIntInput();

        try {
            gradeService.publishAllGradesForCourse(courseId);
            System.out.println("Grades published successfully for course!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewStudentGradesForAdmin() {
        clearScreen();
        System.out.println("=== STUDENT GRADES ===");

        System.out.print("Enter Student ID: ");
        int studentId = getIntInput();

        try {
            var grades = gradeService.getGradesByStudent(studentId);
            if (grades.isEmpty()) {
                System.out.println("No grades found for this student.");
            } else {
                System.out.println("Grades for Student: " + studentService.getStudentById(studentId).getFullName());
                grades.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void updateGrade() {
        clearScreen();
        System.out.println("=== UPDATE GRADE ===");

        System.out.print("Enter Grade ID: ");
        int gradeId = getIntInput();

        System.out.print("New Score (0-100): ");
        double score = getDoubleInput();

        try {
            var grade = gradeService.updateGrade(gradeId, score);
            System.out.println("Grade updated successfully!");
            System.out.println("New Grade Letter: " + grade.getGradeLetter());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Teacher-specific methods
    private void viewTeacherCourses() {
        clearScreen();
        System.out.println("=== MY COURSES ===");

        System.out.print("Enter your Teacher ID: ");
        int teacherId = getIntInput();

        try {
            var courses = courseService.getCoursesByTeacher(teacherId);
            if (courses.isEmpty()) {
                System.out.println("No courses assigned.");
            } else {
                courses.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewCourseEnrollmentsForTeacher() {
        clearScreen();
        System.out.println("=== COURSE ENROLLMENTS ===");

        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();

        try {
            var enrollments = enrollmentService.getEnrollmentsByCourse(courseId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found.");
            } else {
                System.out.println("Course: " + courseService.getCourseById(courseId).getName());
                System.out.println("Enrollments:");
                enrollments.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void assignGrades() {
        clearScreen();
        System.out.println("=== ASSIGN GRADES ===");

        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();

        try {
            var enrollments = enrollmentService.getEnrollmentsByCourse(courseId);
            var approvedEnrollments = enrollments.stream()
                    .filter(e -> e.getStatus() == StatusEnums.EnrollmentStatus.APPROVED)
                    .toList();

            if (approvedEnrollments.isEmpty()) {
                System.out.println("No approved enrollments for this course.");
            } else {
                System.out.println("Approved Students:");
                for (var enrollment : approvedEnrollments) {
                    System.out.println("Student ID: " + enrollment.getStudent().getId() +
                            ", Name: " + enrollment.getStudent().getFullName());

                    System.out.print("Enter score for " + enrollment.getStudent().getFullName() + ": ");
                    double score = getDoubleInput();

                    try {
                        gradeService.assignGrade(enrollment.getStudent().getId(), courseId, score);
                        System.out.println("Grade assigned successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewExamResults() {
        clearScreen();
        System.out.println("=== EXAM RESULTS ===");

        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();

        try {
            var grades = gradeService.getGradesByCourse(courseId);
            if (grades.isEmpty()) {
                System.out.println("No grades found for this course.");
            } else {
                System.out.println("Grades for Course: " + courseService.getCourseById(courseId).getName());
                grades.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Student-specific methods
    private void viewAvailableCourses() {
        clearScreen();
        System.out.println("=== AVAILABLE COURSES ===");

        var courses = courseService.getOpenCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            courses.forEach(System.out::println);
        }

        waitForEnter();
    }

    private void enrollInCourse() {
        clearScreen();
        System.out.println("=== ENROLL IN COURSE ===");

        System.out.print("Enter your Student ID: ");
        int studentId = getIntInput();

        System.out.print("Enter Course ID: ");
        int courseId = getIntInput();

        try {
            var enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrollment request submitted successfully!");
            System.out.println("Your enrollment ID: " + enrollment.getId());
            System.out.println("Status: " + enrollment.getStatus());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewStudentEnrollments() {
        clearScreen();
        System.out.println("=== MY ENROLLMENTS ===");

        System.out.print("Enter your Student ID: ");
        int studentId = getIntInput();

        try {
            var enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found.");
            } else {
                System.out.println("Your Enrollments:");
                enrollments.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewTimetable() {
        clearScreen();
        System.out.println("=== MY TIMETABLE ===");

        System.out.print("Enter your Student ID: ");
        int studentId = getIntInput();

        try {
            // Get student's approved enrollments
            var enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
            var approvedCourseIds = enrollments.stream()
                    .filter(e -> e.getStatus() == StatusEnums.EnrollmentStatus.APPROVED)
                    .map(e -> e.getCourse().getId())
                    .toList();

            if (approvedCourseIds.isEmpty()) {
                System.out.println("No approved courses found.");
            } else {
                System.out.println("Your Exam Schedule:");
                for (int courseId : approvedCourseIds) {
                    var exams = examService.getExamsByCourse(courseId);
                    if (!exams.isEmpty()) {
                        System.out.println("\nCourse: " + courseService.getCourseById(courseId).getName());
                        exams.forEach(exam -> {
                            System.out.println("  Exam: " + exam.getExamDate() + " " + exam.getExamTime());
                            System.out.println("  Classroom: " +
                                    (exam.getClassroom() != null ? exam.getClassroom().getName() : "Not assigned"));
                            System.out.println("  Status: " + exam.getStatus());
                        });
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    private void viewMyGrades() {
        clearScreen();
        System.out.println("=== MY GRADES ===");

        System.out.print("Enter your Student ID: ");
        int studentId = getIntInput();

        try {
            var grades = gradeService.getGradesByStudent(studentId);
            if (grades.isEmpty()) {
                System.out.println("No grades found.");
            } else {
                System.out.println("Your Grades:");
                var publishedGrades = grades.stream()
                        .filter(g -> g.getStatus() == StatusEnums.GradeStatus.PUBLISHED)
                        .toList();

                if (publishedGrades.isEmpty()) {
                    System.out.println("No published grades yet.");
                } else {
                    publishedGrades.forEach(System.out::println);
                    double average = gradeService.getStudentAverage(studentId);
                    System.out.printf("Average Score: %.2f%n", average);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        waitForEnter();
    }

    // Helper methods for input
    private int getIntInput() {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private double getDoubleInput() {
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a number: ");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private LocalDate getDateInput() {
        while (true) {
            try {
                String dateStr = scanner.nextLine();
                return LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.print("Invalid date format. Please use yyyy-MM-dd: ");
            }
        }
    }

    private LocalTime getTimeInput() {
        while (true) {
            try {
                String timeStr = scanner.nextLine();
                return LocalTime.parse(timeStr, TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.print("Invalid time format. Please use HH:mm: ");
            }
        }
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void waitForEnter() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}