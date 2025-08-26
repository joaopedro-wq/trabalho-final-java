package br.ufes.circularmarketplace.log;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class JsonLogger implements LogAdapter {
    private final Path path;
    private final ObjectMapper mapper = new ObjectMapper();

    public JsonLogger(Path path) { this.path = path; }

    @Override
    public void log(Object data) throws IOException {
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }
        String json = mapper.writeValueAsString(Map.of(
                "ts", System.currentTimeMillis(),
                "data", data
        ));
        Files.writeString(path, json + System.lineSeparator(),
                java.nio.file.StandardOpenOption.CREATE,
                java.nio.file.StandardOpenOption.APPEND);
    }
}
