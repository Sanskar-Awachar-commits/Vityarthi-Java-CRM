package edu.ccrm.domain;

import java.util.List;
import java.util.ArrayList;

// Instructor inherits from the abstract class Person
public class Instructor extends Person {

    private String department;
    private List<Course> coursesTaught;

    public Instructor(String id, String fullName, String department) {
        super(id, fullName);
        this.department = department;
        this.coursesTaught = new ArrayList<>();
    }

    // Specific Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }

    @Override
    public void printProfile() {
        System.out.println("Instructor Profile:");
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.fullName);
        System.out.println("Department: " + this.department);
    }
}