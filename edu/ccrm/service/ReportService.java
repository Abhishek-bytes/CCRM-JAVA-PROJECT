package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service dedicated to generating various reports from the application data.
 */
public class ReportService {

    private final DataStore dataStore;

    public ReportService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    /**
     * Calculates the GPA for a single student.
     * @param student The student for whom to calculate the GPA.
     * @return The calculated GPA, or 0.0 if no graded courses are found.
     */
    private double calculateGpaForStudent(Student student) {
        double totalPoints = 0;
        int totalCredits = 0;

        List<Enrollment> enrollments = student.getEnrolledCourses();
        if (enrollments.isEmpty()) {
            return 0.0;
        }

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getGrade() != Grade.NA) {
                totalPoints += enrollment.getGradePoints();
                totalCredits += enrollment.getCourse().getCredits();
            }
        }

        return (totalCredits == 0) ? 0.0 : totalPoints / totalCredits;
    }

    /**
     * Finds and lists the top N performing students based on their GPA.
     * DEMONSTRATES: Stream API for sorting, mapping, and limiting results.
     */
    public void printTopPerformingStudents(int count) {
        System.out.printf("\n--- Top %d Performing Students ---\n", count);

        // Create a temporary map of Student to their calculated GPA
        Map<Student, Double> studentGpas = dataStore.students.values().stream()
            .collect(Collectors.toMap(
                student -> student,
                this::calculateGpaForStudent
            ));
        
        // Sort the map entries by GPA in descending order and print
        studentGpas.entrySet().stream()
            .sorted(Map.Entry.<Student, Double>comparingByValue().reversed())
            .limit(count)
            .forEach(entry -> {
                Student student = entry.getKey();
                double gpa = entry.getValue();
                System.out.printf("RegNo: %-12s | Name: %-20s | GPA: %.2f\n", 
                                  student.getRegNo(), student.getFullName(), gpa);
            });
        System.out.println("------------------------------------");
    }
    
    /**
     * Generates and prints a distribution of student GPAs.
     * DEMONSTRATES: Stream API with Collectors.groupingBy and Collectors.counting.
     */
    public void printGpaDistribution() {
        System.out.println("\n--- GPA Distribution Report ---");
        
        Map<String, Long> distribution = dataStore.students.values().stream()
            .map(this::calculateGpaForStudent)
            .collect(Collectors.groupingBy(gpa -> {
                if (gpa >= 9.0) return "9.0 - 10.0 (Excellent)";
                if (gpa >= 8.0) return "8.0 - 8.9  (Very Good)";
                if (gpa >= 7.0) return "7.0 - 7.9  (Good)";
                if (gpa >= 6.0) return "6.0 - 6.9  (Average)";
                if (gpa > 0) return "Below 6.0  (Needs Improvement)";
                return "Not Graded";
            }, Collectors.counting()));
            
        distribution.forEach((range, count) -> 
            System.out.printf("GPA Range: %-25s | Number of Students: %d\n", range, count)
        );
        System.out.println("--------------------------------");
    }
}

