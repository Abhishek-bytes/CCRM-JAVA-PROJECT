package edu.ccrm.io;

import edu.ccrm.domain.*;
import edu.ccrm.service.DataStore;
import edu.ccrm.util.IdGenerator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// DEMONSTRATES: NIO.2 (Path, Files) and Streams for I/O
public class FileService {

    private static final Path DATA_DIR = Paths.get("data");
    private static final Path STUDENTS_FILE = DATA_DIR.resolve("students.csv");
    private static final Path COURSES_FILE = DATA_DIR.resolve("courses.csv");

    // --- NEW: Paths for importing test data ---
    private static final Path IMPORT_DIR = Paths.get("test-data");
    private static final Path IMPORT_STUDENTS_FILE = IMPORT_DIR.resolve("students.csv");
    private static final Path IMPORT_COURSES_FILE = IMPORT_DIR.resolve("courses.csv");
    private static final Path IMPORT_INSTRUCTORS_FILE = IMPORT_DIR.resolve("instructors.csv");

    /**
     * Imports data from CSV files located in the test-data directory.
     * It skips malformed lines and prints a summary.
     */
    public void importData(DataStore dataStore) throws IOException {
        System.out.println("\nStarting data import...");
        importInstructors(dataStore);
        importStudents(dataStore);
        importCourses(dataStore);
        System.out.println("Data import finished.");
    }

    private void importStudents(DataStore dataStore) {
        if (Files.notExists(IMPORT_STUDENTS_FILE)) {
            System.out.println("Info: " + IMPORT_STUDENTS_FILE + " not found, skipping student import.");
            return;
        }
        int count = 0;
        try (Stream<String> lines = Files.lines(IMPORT_STUDENTS_FILE)) {
            lines.forEach(line -> {
                try {
                    String[] parts = line.split(",");
                    if (parts.length != 6) {
                        System.err.println("Skipping malformed student line: " + line);
                        return;
                    }
                    int id = Integer.parseInt(parts[0].trim());
                    String fullName = parts[1].trim();
                    String email = parts[2].trim();
                    String regNo = parts[3].trim();
                    Student.StudentStatus status = Student.StudentStatus.valueOf(parts[4].trim().toUpperCase());
                    LocalDate regDate = LocalDate.parse(parts[5].trim());
                    
                    Student student = new Student(id, fullName, email, regNo, status, regDate);
                    dataStore.students.put(student.getId(), student);
                } catch (IllegalArgumentException | DateTimeParseException e) {
                    System.err.println("Skipping invalid student data line: " + line + " (" + e.getMessage() + ")");
                }
            });
            count = dataStore.students.size(); // Recalculate size after import
        } catch (IOException e) {
             System.err.println("Error reading students file: " + e.getMessage());
        }
        System.out.println("Successfully imported " + count + " students.");
    }

    private void importCourses(DataStore dataStore) {
         if (Files.notExists(IMPORT_COURSES_FILE)) {
            System.out.println("Info: " + IMPORT_COURSES_FILE + " not found, skipping course import.");
            return;
        }
        int count = 0;
        try (Stream<String> lines = Files.lines(IMPORT_COURSES_FILE)) {
            lines.forEach(line -> {
                try {
                     String[] parts = line.split(",");
                    if (parts.length != 5) {
                        System.err.println("Skipping malformed course line: " + line);
                        return;
                    }
                    String code = parts[0].trim();
                    String title = parts[1].trim();
                    int credits = Integer.parseInt(parts[2].trim());
                    String department = parts[3].trim();
                    Semester semester = Semester.valueOf(parts[4].trim().toUpperCase());
                    
                    Course course = new Course.Builder(code, title)
                        .credits(credits)
                        .department(department)
                        .semester(semester)
                        .build();
                    dataStore.courses.put(course.getCourseCode(), course);
                } catch (IllegalArgumentException e) {
                    System.err.println("Skipping invalid course data line: " + line + " (" + e.getMessage() + ")");
                }
            });
            count = dataStore.courses.size();
        } catch (IOException e) {
             System.err.println("Error reading courses file: " + e.getMessage());
        }
        System.out.println("Successfully imported " + count + " courses.");
    }

    private void importInstructors(DataStore dataStore) {
        if (Files.notExists(IMPORT_INSTRUCTORS_FILE)) {
            System.out.println("Info: " + IMPORT_INSTRUCTORS_FILE + " not found, skipping instructor import.");
            return;
        }
        int count = 0;
        try (Stream<String> lines = Files.lines(IMPORT_INSTRUCTORS_FILE)) {
            lines.forEach(line -> {
                try {
                     String[] parts = line.split(",");
                    if (parts.length != 4) {
                        System.err.println("Skipping malformed instructor line: " + line);
                        return;
                    }
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String email = parts[2].trim();
                    String dept = parts[3].trim();
                    
                    Instructor instructor = new Instructor(id, name, email, dept);
                    dataStore.instructors.put(instructor.getId(), instructor);
                } catch (IllegalArgumentException e) {
                    System.err.println("Skipping invalid instructor data line: " + line + " (" + e.getMessage() + ")");
                }
            });
            count = dataStore.instructors.size();
        } catch (IOException e) {
             System.err.println("Error reading instructors file: " + e.getMessage());
        }
        System.out.println("Successfully imported " + count + " instructors.");
    }

    public void exportData(DataStore dataStore) throws IOException {
        if (Files.notExists(DATA_DIR)) {
            Files.createDirectories(DATA_DIR);
        }
        List<String> studentLines = dataStore.students.values().stream()
                .map(s -> String.join(",", String.valueOf(s.getId()), s.getFullName(), s.getEmail(), s.getRegNo(), s.getStatus().toString(), s.getRegistrationDate().toString()))
                .collect(Collectors.toList());
        Files.write(STUDENTS_FILE, studentLines);
        System.out.println("Successfully exported " + studentLines.size() + " students to " + STUDENTS_FILE);

        List<String> courseLines = dataStore.courses.values().stream()
                .map(c -> String.join(",", c.getCourseCode(), c.getTitle(), String.valueOf(c.getCredits()), c.getDepartment(), c.getSemester().toString()))
                .collect(Collectors.toList());
        Files.write(COURSES_FILE, courseLines);
        System.out.println("Successfully exported " + courseLines.size() + " courses to " + COURSES_FILE);
    }

    public void backupData() throws IOException {
        if (Files.notExists(DATA_DIR)) {
            System.out.println("Data directory does not exist. Nothing to back up.");
            return;
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path backupDir = Paths.get("backup", "ccrm_backup_" + timestamp);
        Files.createDirectories(backupDir);

        try (Stream<Path> files = Files.walk(DATA_DIR)) {
            files.filter(Files::isRegularFile).forEach(source -> {
                try {
                    Path destination = backupDir.resolve(DATA_DIR.relativize(source));
                    Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException e) {
                    new Thread(() -> System.err.println("Failed to back up file: " + source + " - " + e.getMessage())).start();
                }
            });
        }
        System.out.println("Data successfully backed up to: " + backupDir);
        
        long size = calculateDirectorySize(backupDir);
        System.out.printf("Total backup size: %.2f KB%n", size / 1024.0);
    }

    private long calculateDirectorySize(Path path) throws IOException {
        try (Stream<Path> walk = Files.walk(path)) {
            return walk.filter(Files::isRegularFile)
                .mapToLong(p -> {
                    try {
                        return Files.size(p);
                    } catch (IOException e) {
                        System.err.println("Failed to get size for " + p);
                        return 0L;
                    }
                })
                .sum();
        }
    }
}


