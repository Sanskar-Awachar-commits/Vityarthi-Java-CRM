package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Student extends Person {
    private String regNo;
    private String email;
    private Status status;
    private LocalDate enrollmentDate;
    private List<Enrollment> enrolledCourses;

    public Student(String id, String fullName, String regNo, String email) {
        super(id, fullName); // Calls constructor of the abstract parent class
        this.regNo = regNo;
        this.email = email;
        this.status = Status.ACTIVE;
        this.enrollmentDate = LocalDate.now();
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters (Encapsulation)
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public List<Enrollment> getEnrolledCourses() { return enrolledCourses; }

    @Override
    public void printProfile() {
        System.out.println("Student Profile:");
        System.out.println("ID: " + this.getId());
        System.out.println("Name: " + this.getFullName());
        System.out.println("Reg No: " + this.regNo);
        System.out.println("Status: " + this.status);
    }
}