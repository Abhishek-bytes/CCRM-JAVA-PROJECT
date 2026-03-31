package edu.ccrm.service;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;

public class EnrollmentService {
    private final DataStore dataStore;
    private final AppConfig appConfig = AppConfig.getInstance();

    public EnrollmentService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public Enrollment enrollStudent(Student student, Course course)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {

        // Rule 1: Check for duplicate enrollment
        boolean alreadyEnrolled = student.getEnrolledCourses().stream()
                .anyMatch(e -> e.getCourse().getCourseCode().equals(course.getCourseCode()));
        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException(
                    "Student " + student.getRegNo() + " is already enrolled in " + course.getCourseCode());
        }

        // Rule 2: Check for max credit limit
        int currentCredits = student.getEnrolledCourses().stream()
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        if (currentCredits + course.getCredits() > appConfig.getMaxCreditsPerSemester()) {
            throw new MaxCreditLimitExceededException("Enrollment failed: Exceeds max credit limit of "
                    + appConfig.getMaxCreditsPerSemester());
        }

        Enrollment enrollment = new Enrollment(student, course);
        dataStore.enrollments.add(enrollment);
        student.addEnrollment(enrollment); // Link back to student

        return enrollment;
    }

    public void recordGrade(Student student, Course course, Grade grade) {
        student.getEnrolledCourses().stream()
                .filter(e -> e.getCourse().getCourseCode().equals(course.getCourseCode()))
                .findFirst()
                .ifPresent(enrollment -> enrollment.setGrade(grade));
    }

    public void printStudentTranscript(Student student) {
        System.out.println("\n--- Transcript for " + student.getFullName() + " (" + student.getRegNo() + ") ---");
        if (student.getEnrolledCourses().isEmpty()) {
            System.out.println("No courses enrolled.");
            return;
        }

        double totalPoints = 0;
        int totalCredits = 0;

        for (Enrollment enrollment : student.getEnrolledCourses()) {
            Course course = enrollment.getCourse();
            Grade grade = enrollment.getGrade();
            System.out.printf("  %-10s %-30s Credits: %d, Grade: %s%n",
                    course.getCourseCode(), course.getTitle(), course.getCredits(), grade);

            if (grade != Grade.NA) {
                totalPoints += enrollment.getGradePoints();
                totalCredits += course.getCredits();
            }
        }

        double gpa = (totalCredits == 0) ? 0.0 : totalPoints / totalCredits;
        System.out.println("-----------------------------------------------------");
        System.out.printf("GPA: %.2f%n", gpa);
        System.out.println("-----------------------------------------------------\n");
    }
}

