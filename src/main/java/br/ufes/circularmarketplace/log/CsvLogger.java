package br.ufes.circularmarketplace.log;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvLogger implements LogAdapter {
    private final Path path;

    public CsvLogger(Path path) { this.path = path; }

    @Override
    public void log(Object data) throws Exception {
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(path.toFile(), true))) {
            pw.println(String.valueOf(data).replaceAll("[\r\n]+"," "));
        }
    }
}
