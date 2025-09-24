package edu.ccrm.domain;

// Enum for letter grades with corresponding grade points
public enum Grade {
    A(4.0), B(3.0), C(2.0), D(1.0), F(0.0), S(4.0); // S can be for 'satisfactory' which counts towards credits but not GPA

    private final double gradePoint;

    Grade(double gradePoint) {
        this.gradePoint = gradePoint;
    }

    public double getGradePoint() {
        return gradePoint;
    }
}