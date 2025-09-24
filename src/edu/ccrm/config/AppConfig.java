package edu.ccrm.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AppConfig {
    private static AppConfig instance;
    private Path dataFolderPath;
    private Path backupFolderPath;

    // Private constructor to prevent instantiation
    private AppConfig() {
        // Default paths or load from properties file
        this.dataFolderPath = Paths.get("data");
        this.backupFolderPath = Paths.get("data/backup");
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public void loadConfig() {
        // Ensure data and backup directories exist
        try {
            if (!Files.exists(dataFolderPath)) {
                Files.createDirectories(dataFolderPath);
            }
            if (!Files.exists(backupFolderPath)) {
                Files.createDirectories(backupFolderPath);
            }
            System.out.println("Configuration loaded. Data folder at: " + dataFolderPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to create application directories: " + e.getMessage());
        }
    }

    // Getters
    public Path getDataFolderPath() { return dataFolderPath; }
    public Path getBackupFolderPath() { return backupFolderPath; }
}