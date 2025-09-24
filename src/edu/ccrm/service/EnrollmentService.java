package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EnrollmentService {

    private static final EnrollmentService instance = new EnrollmentService();
    private final Map<String, Enrollment> enrollments = new HashMap<>();
    private static final int MAX_CREDITS_PER_SEMESTER = 18;

    private EnrollmentService() {}

    public static EnrollmentService getInstance() {
        return instance;
    }

    public void enrollStudent(Student student, Course course) throws MaxCreditLimitExceededException, DuplicateEnrollmentException {
        // Check for duplicate enrollment
        boolean alreadyEnrolled = student.getEnrolledCourses().stream()
                .anyMatch(e -> e.getCourse().equals(course));
        if (alreadyEnrolled) {
            throw new DuplicateEnrollmentException("Student is already enrolled in this course.");
        }

        // Check for credit limit
        int currentCredits = student.getEnrolledCourses().stream()
                .filter(e -> e.getCourse().getSemester().equals(course.getSemester()))
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Enrolling in this course would exceed the " + MAX_CREDITS_PER_SEMESTER + " credit limit.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        student.getEnrolledCourses().add(enrollment);
        enrollments.put(student.getId() + "_" + course.getCode(), enrollment);
        System.out.println("Enrollment successful.");
    }

    public void recordGrade(String studentId, String courseCode, int rawScore) {
        String key = studentId + "_" + courseCode;
        Enrollment enrollment = enrollments.get(key);
        if (enrollment != null) {
            enrollment.setRawScore(rawScore);
            System.out.println("Grade recorded for " + enrollment.getStudent().getFullName() + " in " + enrollment.getCourse().getTitle());
        } else {
            System.err.println("Enrollment not found.");
        }
    }

    public Collection<Enrollment> getAllEnrollments() {
        return enrollments.values();
    }
}