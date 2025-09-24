package edu.ccrm.domain;

public final class Course { // Made final to demonstrate immutability

    private final String code;
    private final String title;
    private final int credits;
    private final Instructor instructor;
    private final Semester semester;

    // Private constructor for the Builder
    private Course(Builder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
    }

    // Getters for final fields
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public Instructor getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }

    @Override
    public String toString() {
        return "Course{" +
               "code='" + code + '\'' +
               ", title='" + title + '\'' +
               ", credits=" + credits +
               ", semester=" + (semester != null ? semester.getDescription() : "N/A") +
               '}';
    }

    // The Builder static nested class
    public static class Builder {
        private final String code; // Mandatory fields
        private final String title; // Mandatory fields
        private int credits = 0; // Default values for optional fields
        private Instructor instructor;
        private Semester semester;

        public Builder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public Builder withCredits(int credits) {
            this.credits = credits;
            return this;
        }

        public Builder withInstructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Builder inSemester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public Course build() {
            return new Course(this);
        }
    }
}