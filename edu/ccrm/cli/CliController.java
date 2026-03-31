package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.exception.CcrnException;
import edu.ccrm.io.FileService;
import edu.ccrm.service.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CliController {

    private final Scanner scanner = new Scanner(System.in);
    private final DataStore dataStore = new DataStore();
    private final StudentService studentService = new StudentService(dataStore);
    private final CourseService courseService = new CourseService(dataStore);
    private final EnrollmentService enrollmentService = new EnrollmentService(dataStore);
    private final FileService fileService = new FileService();
    // --- NEW: Instantiate ReportService ---
    private final ReportService reportService = new ReportService(dataStore);

    public void start() {
        addSampleData();
        
        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        handleStudentMenu();
                        break;
                    case 2:
                        handleCourseMenu();
                        break;
                    case 3:
                        handleEnrollmentMenu();
                        break;
                    case 4:
                        handleFileMenu();
                        break;
                    // --- NEW: Reports Menu Option ---
                    case 5:
                        handleReportsMenu();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        scanner.close();
    }

    // --- UPDATED: Main Menu ---
    private void printMainMenu() {
        System.out.println("\n--- CCRM Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment & Grading");
        System.out.println("4. File Utilities");
        System.out.println("5. Generate Reports"); // <-- NEW
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
    
    // --- NEW: Reports Menu Handler ---
    private void handleReportsMenu() {
        System.out.println("\n--- Reports Menu ---");
        System.out.println("1. View Top Performing Students");
        System.out.println("2. View GPA Distribution");
        System.out.print("Enter your choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("How many top students to display? ");
                    int count = Integer.parseInt(scanner.nextLine());
                    reportService.printTopPerformingStudents(count);
                    break;
                case 2:
                    reportService.printGpaDistribution();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }

    // --- Student Menu Handler (No changes) ---
    private void handleStudentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add New Student");
        System.out.println("2. List All Students");
        System.out.println("3. View Student Profile");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch(choice) {
                case 1:
                    System.out.print("Enter Full Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Registration Number: ");
                    String regNo = scanner.nextLine();
                    Student newStudent = studentService.addStudent(name, email, regNo);
                    System.out.println("Student added successfully: " + newStudent.getDetails());
                    break;
                case 2:
                    System.out.println("\n--- All Students ---");
                    studentService.getAllStudents().forEach(s -> System.out.println(s.getDetails()));
                    break;
                case 3:
                    System.out.print("Enter Student Registration Number: ");
                    String searchRegNo = scanner.nextLine();
                    studentService.findStudentByRegNo(searchRegNo)
                        .ifPresentOrElse(
                            enrollmentService::printStudentTranscript,
                            () -> System.out.println("Student not found.")
                        );
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    
    // --- Course Menu Handler (No changes) ---
    private void handleCourseMenu() {
         System.out.println("\n--- Course Management ---");
        System.out.println("1. Add New Course");
        System.out.println("2. List All Courses");
        System.out.println("3. Assign Instructor to Course");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch(choice) {
                case 1:
                    System.out.print("Enter Course Code (e.g., CS101): ");
                    String code = scanner.nextLine();
                    System.out.print("Enter Course Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Credits: ");
                    int credits = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();
                    Course newCourse = new Course.Builder(code, title).credits(credits).department(dept).build();
                    courseService.addCourse(newCourse);
                    System.out.println("Course added: " + newCourse);
                    break;
                case 2:
                    System.out.println("\n--- All Courses (Sorted by Code) ---");
                    courseService.getAllCourses().stream()
                        .sorted(Comparator.comparing(Course::getCourseCode))
                        .forEach(System.out::println);
                    break;
                case 3:
                     System.out.print("Enter Course Code: ");
                     String courseCode = scanner.nextLine();
                     System.out.print("Enter Instructor ID: ");
                     int instId = Integer.parseInt(scanner.nextLine());
                     
                     Course courseToAssign = courseService.findCourseByCode(courseCode).orElse(null);
                     Instructor instructorToAssign = courseService.findInstructorById(instId).orElse(null);
                     
                     if (courseToAssign != null && instructorToAssign != null) {
                         courseToAssign.setInstructor(instructorToAssign);
                         instructorToAssign.assignCourse(courseToAssign);
                         System.out.println("Assigned " + instructorToAssign.getFullName() + " to " + courseToAssign.getTitle());
                     } else {
                         System.out.println("Course or Instructor not found.");
                     }
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    
    // --- Enrollment Menu Handler (No changes) ---
    private void handleEnrollmentMenu() {
        System.out.println("\n--- Enrollment & Grading ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Record Grade for Student");
        System.out.print("Enter your choice: ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch(choice) {
                case 1:
                    System.out.print("Enter Student Registration Number: ");
                    String regNo = scanner.nextLine();
                    System.out.print("Enter Course Code: ");
                    String courseCode = scanner.nextLine();
                    
                    Student student = studentService.findStudentByRegNo(regNo).orElse(null);
                    Course course = courseService.findCourseByCode(courseCode).orElse(null);
                    
                    if(student != null && course != null) {
                        try {
                           enrollmentService.enrollStudent(student, course);
                           System.out.println("Enrollment successful!");
                        } catch (CcrnException e) {
                           System.err.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Student or Course not found.");
                    }
                    break;
                case 2:
                    System.out.print("Enter Student Registration Number: ");
                    String gradeRegNo = scanner.nextLine();
                    System.out.print("Enter Course Code: ");
                    String gradeCourseCode = scanner.nextLine();
                    System.out.print("Enter Grade (S, A, B, C, D, E, F): ");
                    String gradeStr = scanner.nextLine().toUpperCase();

                    Student gradeStudent = studentService.findStudentByRegNo(gradeRegNo).orElse(null);
                    Course gradeCourse = courseService.findCourseByCode(gradeCourseCode).orElse(null);

                    if (gradeStudent != null && gradeCourse != null) {
                        try {
                            Grade grade = Grade.valueOf(gradeStr);
                            enrollmentService.recordGrade(gradeStudent, gradeCourse, grade);
                            System.out.println("Grade recorded successfully.");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid grade entered. Please use one of: " + Arrays.toString(Grade.values()));
                        }
                    } else {
                         System.out.println("Student or Course not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    
    // --- File Menu Handler (No Changes) ---
    private void handleFileMenu() {
        System.out.println("\n--- File Utilities ---");
        System.out.println("1. Export All Data to Files");
        System.out.println("2. Create Backup");
        System.out.println("3. Import Data from Files"); 
        System.out.print("Enter your choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            try {
                switch (choice) {
                    case 1:
                        fileService.exportData(dataStore);
                        break;
                    case 2:
                        fileService.backupData();
                        break;
                    case 3: 
                        fileService.importData(dataStore);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
            } catch (IOException e) {
                System.err.println("A file operation failed: " + e.getMessage());
            } 
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }
    
    // --- Sample Data (No Changes) ---
    private void addSampleData() {
        Instructor inst1 = courseService.addInstructor("Dr. Alan Turing", "alan@ccrm.edu", "Computer Science");
        Instructor inst2 = courseService.addInstructor("Dr. Marie Curie", "marie@ccrm.edu", "Physics");

        Course cs101 = new Course.Builder("CS101", "Introduction to Programming").credits(4).department("Computer Science").instructor(inst1).build();
        Course cs201 = new Course.Builder("CS201", "Data Structures").credits(4).department("Computer Science").instructor(inst1).build();
        Course phy101 = new Course.Builder("PHY101", "Classical Mechanics").credits(3).department("Physics").semester(Semester.SPRING).instructor(inst2).build();
        courseService.addCourse(cs101);
        courseService.addCourse(cs201);
        courseService.addCourse(phy101);
        inst1.assignCourse(cs101);
        inst1.assignCourse(cs201);
        inst2.assignCourse(phy101);
        
        Student s1 = studentService.addStudent("Alice Wonderland", "alice@ccrm.edu", "S1001");
        Student s2 = studentService.addStudent("Bob Builder", "bob@ccrm.edu", "S1002");
        
        try {
            enrollmentService.enrollStudent(s1, cs101);
            enrollmentService.enrollStudent(s1, phy101);
            enrollmentService.enrollStudent(s2, cs101);
            
            enrollmentService.recordGrade(s1, cs101, Grade.A);
            enrollmentService.recordGrade(s1, phy101, Grade.B);
            enrollmentService.recordGrade(s2, cs101, Grade.S);

        } catch (CcrnException e) {
            System.err.println("Error initializing sample data: " + e.getMessage());
        }
    }
}


