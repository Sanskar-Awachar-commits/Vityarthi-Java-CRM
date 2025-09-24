package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.io.FileService;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.util.RecursionUtil;

import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = StudentService.getInstance();
    private static final CourseService courseService = CourseService.getInstance();
    private static final EnrollmentService enrollmentService = EnrollmentService.getInstance();
    private static final FileService fileService = new FileService();

    public static void main(String[] args) {
        AppConfig.getInstance().loadConfig();
        System.out.println("Welcome to Campus Course & Records Manager (CCRM)!");
        System.out.println("Running on Java SE platform. See README for details on Java platforms.");
        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> manageStudents();
                case "2" -> manageCourses();
                case "3" -> manageEnrollmentAndGrades();
                case "4" -> handleFileOperations();
                case "5" -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        System.out.println("Exiting CCRM. Goodbye!");
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollment & Grades");
        System.out.println("4. File Operations (Import/Export/Backup)");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void manageStudents() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Go back");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                System.out.print("Enter ID: ");
                String id = scanner.nextLine();
                System.out.print("Enter Full Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Reg No: ");
                String regNo = scanner.nextLine();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                studentService.addStudent(new Student(id, name, regNo, email));
                break;
            case "2":
                Collection<Student> allStudents = studentService.getAllStudents();

                Student[] studentArray = allStudents.toArray(new Student[0]);
                Arrays.sort(studentArray, Comparator.comparing(Student::getRegNo));
                for (Student s : studentArray) {
                    s.printProfile();
                }
                break;
            default:
                break;
        }
    }

    private static void manageCourses() {
        System.out.println("\n--- Course Management ---");
        System.out.println("1. Add Course");
        System.out.println("2. List All Courses");
        System.out.println("3. Search by Title");
        System.out.println("4. Go back");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":

                System.out.print("Enter Code: ");
                String code = scanner.nextLine();
                System.out.print("Enter Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Credits: ");
                int credits = Integer.parseInt(scanner.nextLine());
                Course newCourse = new Course.Builder(code, title).withCredits(credits).build();
                courseService.addCourse(newCourse);
                break;
            case "2":
                courseService.getAllCourses().forEach(c -> System.out.println(c.toString()));
                break;
            case "3":
                System.out.print("Enter keyword: ");
                String keyword = scanner.nextLine();
                courseService.searchByTitle(keyword).forEach(c -> System.out.println(c.getTitle()));
                break;
            default:
                break;
        }
    }

    private static void manageEnrollmentAndGrades() {
        System.out.println("\n--- Enrollment & Grades ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Record a Grade");
        System.out.println("3. Print Student Transcript");
        System.out.println("4. Go back");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                System.out.print("Enter Student ID: ");
                String studentId = scanner.nextLine();
                System.out.print("Enter Course Code: ");
                String courseCode = scanner.nextLine();
                Student student = studentService.getStudentById(studentId);
                Course course = courseService.getCourseByCode(courseCode);
                if (student != null && course != null) {
                    try {
                        enrollmentService.enrollStudent(student, course);
                    } catch (MaxCreditLimitExceededException | DuplicateEnrollmentException e) {
                        System.err.println("Error: " + e.getMessage());
                    }
                } else {
                    System.err.println("Student or Course not found.");
                }
                break;
            case "2":
                System.out.print("Enter Student ID: ");
                studentId = scanner.nextLine();
                System.out.print("Enter Course Code: ");
                courseCode = scanner.nextLine();
                System.out.print("Enter Raw Score: ");
                int score = Integer.parseInt(scanner.nextLine());
                enrollmentService.recordGrade(studentId, courseCode, score);
                break;
            case "3":
                System.out.print("Enter Student ID: ");
                studentId = scanner.nextLine();
                Student s = studentService.getStudentById(studentId);
                if (s != null) {
                    printTranscript(s);
                } else {
                    System.err.println("Student not found.");
                }
                break;
            default:
                break;
        }
    }

    private static void printTranscript(Student student) {
        System.out.println("\n--- Transcript for " + student.getFullName() + " ---");
        double totalGradePoints = 0;
        int totalCredits = 0;
        for (Enrollment e : student.getEnrolledCourses()) {
            System.out.println(e.getCourse().getTitle() + ": " + e.getGrade().name());
            totalGradePoints += e.getGrade().getGradePoint() * e.getCourse().getCredits();
            totalCredits += e.getCourse().getCredits();
        }
        double gpa = totalCredits > 0 ? totalGradePoints / totalCredits : 0;
        System.out.printf("GPA: %.2f%n", gpa);
    }

    private static void handleFileOperations() {
        System.out.println("\n--- File Operations ---");
        System.out.println("1. Import Students");
        System.out.println("2. Import Courses");
        System.out.println("3. Export Data");
        System.out.println("4. Backup Data");
        System.out.println("5. Show Backup Folder Size");
        System.out.println("6. Go back");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        try {
            switch (choice) {
                case "1":
                    fileService.importStudents("students.csv");
                    break;
                case "2":
                    fileService.importCourses("courses.csv");
                    break;
                case "3":
                    fileService.exportData();
                    break;
                case "4":
                    fileService.backupData();
                    break;
                case "5":
                    long size = RecursionUtil.getDirectorySize(AppConfig.getInstance().getBackupFolderPath());
                    System.out.printf("Backup directory size: %.2f MB%n", size / 1024.0 / 1024.0);
                    break;
                default:
                    break;
            }
        } catch (IOException e) {
            System.err.println("File operation failed: " + e.getMessage());
        }
    }
}