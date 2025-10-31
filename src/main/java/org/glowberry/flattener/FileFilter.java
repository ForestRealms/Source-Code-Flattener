package org.glowberry.flattener;

import java.nio.file.Path;

public interface FileFilter {
    boolean shouldProcess(Path path);
}
