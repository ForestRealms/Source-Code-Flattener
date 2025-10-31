package org.glowberry.flattener;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import static java.nio.file.Paths.get;

public class SourceCodeFlattener {
    private final static Path rootPath = get("");
    private final static Path outputPath = get("source-code.txt");
    private final static FileFilter FILE_FILTER = path -> true;
    private final static FileProcessor fileProcessor = new DefaultFileProcessor(FILE_FILTER, rootPath);

    public static void main(String[] args) {
        start();
    }

    private static void start() {
        try (BufferedWriter writer = Files.newBufferedWriter(
                outputPath,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            fileProcessor.processDirectory(rootPath, writer);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }



}
