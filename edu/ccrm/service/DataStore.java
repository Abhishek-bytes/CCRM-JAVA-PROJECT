package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/**
 * A simple in-memory data store for the application entities.
 * This class holds all the application data during runtime.
 */
public class DataStore {
    public final Map<Integer, Student> students = new ConcurrentHashMap<>();
    public final Map<String, Course> courses = new ConcurrentHashMap<>();
    public final Map<Integer, Instructor> instructors = new ConcurrentHashMap<>();
    public final List<Enrollment> enrollments = new ArrayList<>();
}

