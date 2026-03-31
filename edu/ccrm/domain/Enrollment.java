package edu.ccrm.domain;

import java.time.LocalDateTime;

public class Enrollment {
    private Student student;
    private Course course;
    private LocalDateTime enrollmentDate;
    private Grade grade;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDateTime.now();
        this.grade = Grade.NA; // Not graded yet
    }

    public double getGradePoints() {
        return grade.getPoints() * course.getCredits();
    }
    
    // Getters and Setters
    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
    
    @Override
    public String toString() {
        return String.format("Enrollment[Student: %s, Course: %s, Grade: %s]",
                student.getRegNo(), course.getCourseCode(), grade);
    }
}

