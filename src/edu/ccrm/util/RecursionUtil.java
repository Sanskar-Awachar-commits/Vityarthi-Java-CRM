package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class RecursionUtil {

    public static long getDirectorySize(Path dir) throws IOException {
        return Files.walk(dir)
                .filter(Files::isRegularFile)
                .mapToLong(p -> {
                    try {
                        return Files.size(p);
                    } catch (IOException e) {
                        System.err.println("Could not get file size for " + p + ": " + e.getMessage());
                        return 0L;
                    }
                })
                .sum();
    }

    public static void listFilesRecursively(Path dir, int depth) throws IOException {
        System.out.println("Listing files in " + dir + " at depth " + depth);
        Files.walk(dir)
                .limit(depth + 1)
                .forEach(System.out::println);
    }
}