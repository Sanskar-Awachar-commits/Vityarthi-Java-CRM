package edu.ccrm.domain;

import java.time.LocalDateTime;

public class Enrollment {

    private Student student;
    private Course course;
    private Grade grade;
    private LocalDateTime enrollmentDate;
    private int rawScore;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDateTime.now();
    }

    // Getters and Setters...
    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public LocalDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public int getRawScore() {
        return rawScore;
    }

    public void setRawScore(int rawScore) {
        this.rawScore = rawScore;
        // Logic to compute grade from raw score
        if (rawScore >= 90) {
            this.grade = Grade.A;
        } else if (rawScore >= 80) {
            this.grade = Grade.B;
        } else if (rawScore >= 70) {
            this.grade = Grade.C;
        } else if (rawScore >= 60) {
            this.grade = Grade.D;
        } else {
            this.grade = Grade.F;
        }
    }
}