package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Student;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.StudentService;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class FileService {

    private static final DateTimeFormatter BACKUP_FOLDER_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd-HHmmss");
    private final Path dataPath = AppConfig.getInstance().getDataFolderPath();
    private final Path backupPath = AppConfig.getInstance().getBackupFolderPath();

    public void importStudents(String fileName) throws IOException {
        Path filePath = dataPath.resolve(fileName);
        if (!Files.exists(filePath)) {
            throw new NoSuchFileException("File not found: " + filePath);
        }

        try (var lines = Files.lines(filePath)) {
            List<Student> students = lines.skip(1) // Skip header
                    .map(line -> line.split(","))
                    .map(parts -> new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()))
                    .collect(Collectors.toList());
            students.forEach(StudentService.getInstance()::addStudent);
            System.out.println("Imported " + students.size() + " students.");
        }
    }

    public void importCourses(String fileName) throws IOException {
        Path filePath = dataPath.resolve(fileName);
        if (!Files.exists(filePath)) {
            throw new NoSuchFileException("File not found: " + filePath);
        }

        try (var lines = Files.lines(filePath)) {
            List<Course> courses = lines.skip(1) // Skip header
                    .map(line -> line.split(","))
                    .map(parts -> new Course.Builder(parts[0].trim(), parts[1].trim()).withCredits(Integer.parseInt(parts[2].trim())).build())
                    .collect(Collectors.toList());
            courses.forEach(CourseService.getInstance()::addCourse);
            System.out.println("Imported " + courses.size() + " courses.");
        }
    }

    public void exportData() throws IOException {
        // Export students
        Path studentsFile = dataPath.resolve("students_export.txt");
        List<String> studentLines = StudentService.getInstance().getAllStudents().stream()
                .map(s -> s.getId() + "," + s.getFullName() + "," + s.getRegNo() + "," + s.getEmail())
                .collect(Collectors.toList());
        Files.write(studentsFile, studentLines);
        System.out.println("Exported student data to: " + studentsFile.toAbsolutePath());

        // Export courses
        Path coursesFile = dataPath.resolve("courses_export.txt");
        List<String> courseLines = CourseService.getInstance().getAllCourses().stream()
                .map(c -> c.getCode() + "," + c.getTitle() + "," + c.getCredits())
                .collect(Collectors.toList());
        Files.write(coursesFile, courseLines);
        System.out.println("Exported course data to: " + coursesFile.toAbsolutePath());
    }

    public void backupData() throws IOException {
        String timestamp = LocalDateTime.now().format(BACKUP_FOLDER_FORMATTER);
        Path newBackupDir = backupPath.resolve("backup_" + timestamp);
        Files.createDirectory(newBackupDir);

        Files.walk(dataPath, 1) // Walk the data directory, max depth 1
                .filter(p -> !Files.isDirectory(p) && !p.getFileName().toString().startsWith("backup"))
                .forEach(source -> {
                    try {
                        Files.copy(source, newBackupDir.resolve(source.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        System.err.println("Failed to copy file during backup: " + e.getMessage());
                    }
                });
        System.out.println("Backup created at: " + newBackupDir.toAbsolutePath());
    }
}