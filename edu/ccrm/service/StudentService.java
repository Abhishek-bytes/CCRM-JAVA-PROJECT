package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.util.IdGenerator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentService {
    private final DataStore dataStore;

    public StudentService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public Student addStudent(String fullName, String email, String regNo) {
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, fullName, email, regNo);
        dataStore.students.put(id, student);
        return student;
    }

    public Optional<Student> findStudentById(int id) {
        return Optional.ofNullable(dataStore.students.get(id));
    }
    
    public Optional<Student> findStudentByRegNo(String regNo) {
        return dataStore.students.values().stream()
                .filter(s -> s.getRegNo().equalsIgnoreCase(regNo))
                .findFirst();
    }

    public List<Student> getAllStudents() {
        return dataStore.students.values().stream().collect(Collectors.toList());
    }
}

