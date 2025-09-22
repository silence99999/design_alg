package algo.util;

import java.io.*;
import java.nio.file.*;

public class CsvWriter {
    private final Path path;
    public CsvWriter(String pathStr) throws IOException {
        path = Paths.get(pathStr);
        Files.createDirectories(path.getParent());
        if (!Files.exists(path)) Files.write(path, "algorithm,n,input_type,run_id,time_ms,max_depth,comparisons,swaps,allocations\n".getBytes(), StandardOpenOption.CREATE);
    }
    public void appendLine(String line) throws IOException {
        Files.write(path, (line + "\n").getBytes(), StandardOpenOption.APPEND);
    }
}
