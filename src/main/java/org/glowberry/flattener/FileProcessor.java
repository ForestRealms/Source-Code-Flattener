package org.glowberry.flattener;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Path;

public interface FileProcessor {
    void processDirectory(Path currentDir, BufferedWriter writer) throws IOException;
    void processFile(Path rootPath, Path file, BufferedWriter writer) throws IOException;
}
