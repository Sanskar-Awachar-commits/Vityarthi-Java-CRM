package edu.ccrm.domain;

// Enum for semesters with a descriptive name
public enum Semester {
    FALL("Fall Semester"),
    SPRING("Spring Semester"),
    SUMMER("Summer Semester");

    private final String description;

    Semester(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}