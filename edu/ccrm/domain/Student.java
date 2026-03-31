package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// DEMONSTRATES: Inheritance (extends Person)
public class Student extends Person {
    private String regNo;
    private StudentStatus status;
    private LocalDate registrationDate;
    private List<Enrollment> enrolledCourses;

    // DEMONSTRATES: Constructors in inheritance with super()
    public Student(int id, String fullName, String email, String regNo) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.status = StudentStatus.ACTIVE; // Default status
        this.registrationDate = LocalDate.now(); // DEMONSTRATES: Date/Time API
        this.enrolledCourses = new ArrayList<>();
    }
    
    // Overloaded constructor for file loading
    public Student(int id, String fullName, String email, String regNo, StudentStatus status, LocalDate registrationDate) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.status = status;
        this.registrationDate = registrationDate;
        this.enrolledCourses = new ArrayList<>();
    }


    // DEMONSTRATES: Polymorphism (overriding an abstract method)
    @Override
    public String getDetails() {
        String courses = enrolledCourses.isEmpty() ? "None" : enrolledCourses.stream()
                .map(e -> e.getCourse().getCourseCode())
                .collect(Collectors.joining(", "));
        return String.format("Student [ID: %d, RegNo: %s, Name: %s, Status: %s, Enrolled: %s]",
                getId(), regNo, getFullName(), status, courses);
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrolledCourses.add(enrollment);
    }
    
    // Getters and Setters
    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public List<Enrollment> getEnrolledCourses() {
        return enrolledCourses;
    }

    // Enum defined inside a class (can also be top-level)
    public enum StudentStatus {
        ACTIVE, INACTIVE, GRADUATED
    }
}

