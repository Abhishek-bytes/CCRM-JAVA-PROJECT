package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Instructor extends Person {
    private String department;
    private List<Course> assignedCourses;

    public Instructor(int id, String fullName, String email, String department) {
        super(id, fullName, email);
        this.department = department;
        this.assignedCourses = new ArrayList<>();
    }

    @Override
    public String getDetails() {
        String courses = assignedCourses.isEmpty() ? "None" : assignedCourses.stream()
            .map(Course::getCourseCode)
            .collect(Collectors.joining(", "));
        return String.format("Instructor [ID: %d, Name: %s, Department: %s, Teaching: %s]",
                getId(), getFullName(), department, courses);
    }
    
    public void assignCourse(Course course){
        assignedCourses.add(course);
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getAssignedCourses() {
        return new ArrayList<>(assignedCourses); // Defensive copy
    }
}

