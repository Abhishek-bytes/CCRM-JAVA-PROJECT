package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CourseService {
    private final DataStore dataStore;

    public CourseService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public Course addCourse(Course course) {
        dataStore.courses.put(course.getCourseCode(), course);
        return course;
    }

    public Optional<Course> findCourseByCode(String courseCode) {
        return Optional.ofNullable(dataStore.courses.get(courseCode.toUpperCase()));
    }
    
    public Optional<Instructor> findInstructorById(int id) {
        return Optional.ofNullable(dataStore.instructors.get(id));
    }
    
    public Instructor addInstructor(String name, String email, String department) {
        int id = IdGenerator.getNextInstructorId();
        Instructor instructor = new Instructor(id, name, email, department);
        dataStore.instructors.put(id, instructor);
        return instructor;
    }
    
    public List<Instructor> getAllInstructors() {
        return dataStore.instructors.values().stream().collect(Collectors.toList());
    }

    public List<Course> getAllCourses() {
        return dataStore.courses.values().stream().collect(Collectors.toList());
    }

    // DEMONSTRATES: Stream API for filtering
    public List<Course> searchCourses(String keyword, String department, Semester semester) {
        Stream<Course> courseStream = dataStore.courses.values().stream();
        if (keyword != null && !keyword.isEmpty()) {
            courseStream = courseStream.filter(c -> c.getTitle().toLowerCase().contains(keyword.toLowerCase()));
        }
        if (department != null && !department.isEmpty()) {
            courseStream = courseStream.filter(c -> c.getDepartment().equalsIgnoreCase(department));
        }
        if (semester != null) {
            courseStream = courseStream.filter(c -> c.getSemester() == semester);
        }
        return courseStream.collect(Collectors.toList());
    }
}

