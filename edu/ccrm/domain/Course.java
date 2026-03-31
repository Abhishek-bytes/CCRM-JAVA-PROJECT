package edu.ccrm.domain;

// DEMONSTRATES: Builder Pattern
public class Course {
    private final String courseCode; // e.g., CS101
    private final String title;
    private final int credits;
    private final String department;
    private Instructor instructor;
    private final Semester semester;

    // Private constructor to be used by the Builder
    private Course(Builder builder) {
        this.courseCode = builder.courseCode;
        this.title = builder.title;
        this.credits = builder.credits;
        this.department = builder.department;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }
    
    public String getDepartment() {
        return department;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public Semester getSemester() {
        return semester;
    }

    // Setter for instructor, as it can be assigned later
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    // DEMONSTRATES: Static nested class for the Builder
    public static class Builder {
        private final String courseCode;
        private final String title;
        private int credits = 3; // Default value
        private String department = "General"; // Default value
        private Instructor instructor;
        private Semester semester = Semester.FALL; // Default value

        public Builder(String courseCode, String title) {
            this.courseCode = courseCode;
            this.title = title;
        }

        public Builder credits(int credits) {
            this.credits = credits;
            return this;
        }
        
        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Builder semester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public Course build() {
            return new Course(this);
        }
    }

    @Override
    public String toString() {
        String instructorName = (instructor != null) ? instructor.getFullName() : "Not Assigned";
        return String.format("Course[%s: %s, Credits: %d, Dept: %s, Semester: %s, Instructor: %s]",
                courseCode, title, credits, department, semester, instructorName);
    }
}

