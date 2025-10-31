# Source Code Flattener

A high-performance Java utility for consolidating complex project structures into a single flat text file. Perfect for code analysis, archival, or intellectual property applications.

## 🚀 Quick Start

1. **Configure paths** in `SourceCodeFlattener.java`：

```java
private final static Path rootPath = get("YOUR_SOURCE_CODE_PATH");
private final static Path outputPath = get("source-code.txt");
```
2. **Use default implementations**: The default `FileFilter` processes all files (no filtering).
```java
private final static FileFilter FILE_FILTER = path -> true; // Process all files
private final static FileProcessor fileProcessor = new DefaultFileProcessor(FILE_FILTER, rootPath);
```
3. **Run the application**:
```shell
mvn compile
java -cp target/classes org.glowberry.flattener.SourceCodeFlattener
+
```

4. **Get organized output** in `source-code.txt` with clear file boundaries.

## ✨ Architecture Highlights

### 🏗️ Extensible by Design
- **Pluggable Filter Interface**: Implement `FileFilter` to define custom inclusion rules
- **Flexible Processing**: Replace `FileProcessor` for specialized traversal logic
- **Interface Segregation**: Clean separation between filtering, processing, and output

### 🎮 Customization First
The tool provides sensible defaults while empowering complete customization:
```java
// Implement your own filtering logic
public class CustomFilter implements FileFilter {
    @Override
    public boolean shouldProcess(Path path) {
        return path.toString().endsWith(".java"); // Your rules
    }
}
// Use with existing processor
FileProcessor processor = new CustomFileProcessor(new CustomFilter(), rootPath);
```

