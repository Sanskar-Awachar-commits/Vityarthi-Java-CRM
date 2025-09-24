package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class StudentService {

    private static final StudentService instance = new StudentService();
    private final Map<String, Student> students = new HashMap<>();

    private StudentService() {
        // Private constructor for Singleton pattern
    }

    public static StudentService getInstance() {
        return instance;
    }

    public void addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            // Can throw a custom exception here
            System.err.println("Student with ID " + student.getId() + " already exists.");
            return;
        }
        students.put(student.getId(), student);
    }

    public Student getStudentById(String id) {
        return students.get(id);
    }

    public Collection<Student> getAllStudents() {
        return students.values();
    }
}