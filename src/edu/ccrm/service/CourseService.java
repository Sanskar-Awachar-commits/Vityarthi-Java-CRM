package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CourseService {

    private static final CourseService instance = new CourseService();
    private final Map<String, Course> courses = new HashMap<>();

    private CourseService() {
        // Private constructor for Singleton pattern
    }

    public static CourseService getInstance() {
        return instance;
    }

    public void addCourse(Course course) {
        if (courses.containsKey(course.getCode())) {
            // Can throw custom exception
            System.err.println("Course with code " + course.getCode() + " already exists.");
            return;
        }
        courses.put(course.getCode(), course);
    }

    public Course getCourseByCode(String code) {
        return courses.get(code);
    }

    public Collection<Course> getAllCourses() {
        return courses.values();
    }

    // Using Streams and a lambda predicate to filter courses by instructor
    public Collection<Course> getCoursesByInstructor(Instructor instructor) {
        return courses.values().stream()
                .filter(c -> c.getInstructor() != null && c.getInstructor().equals(instructor))
                .collect(Collectors.toList());
    }

    // Added searchByTitle method using the Stream API
    public Collection<Course> searchByTitle(String keyword) {
        return courses.values().stream()
                .filter(c -> c.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}