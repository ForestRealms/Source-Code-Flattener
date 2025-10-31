package org.glowberry.flattener;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DefaultFileProcessor implements FileProcessor {

    private final FileFilter fileFilter;
    private final Path rootPath;

    public DefaultFileProcessor(FileFilter fileFilter, Path rootPath) {
        this.fileFilter = fileFilter;
        this.rootPath = rootPath;
    }

    @Override
    public void processDirectory(Path currentDir, BufferedWriter writer) throws IOException {
        // Make sure the stream closed automatically
        try (var stream = Files.list(currentDir)) {
            stream.sorted() // Alphabetic sequence
                    .forEach(path -> {
                        try {
                            if (Files.isDirectory(path)) {
                                // If Path points to a directory, recursively process it until Path points to a specific file.
                                processDirectory(path, writer);
                            } else {
                                // If path point to a file, we process this file
                                processFile(rootPath, path, writer);
                            }
                        } catch (IOException e) {
                            System.err.println("Processing directory failed: " + path + " - " + e.getMessage());
                        }
                    });
        }
    }

    @Override
    public void processFile(Path rootPath, Path file, BufferedWriter writer) throws IOException {
        // Record the time spent
        final long start = System.nanoTime();
        if (!fileFilter.shouldProcess(file)) return;
        // Obtain the path of the current file relative to the root path
        String relativePath = rootPath.relativize(file).toString().replace('\\', '/');

        // File header
        writer.write("// File: " + relativePath);
        writer.newLine();
        writer.newLine();

        // Read and write the contents of the file
        long lineCount = 0;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
                lineCount++;
            }
        }

        // 写入文件尾
        writer.newLine();
        writer.write("// ====================== EOF ======================");
        writer.newLine();
        final long end = System.nanoTime();
        System.out.println("Processed: " + relativePath + " (" + lineCount + " lines)，Time spent: " + (end - start) / 1e6 + "ms");
    }
}
