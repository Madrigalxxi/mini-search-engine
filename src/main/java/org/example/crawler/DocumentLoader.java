package org.example.crawler;

import org.example.model.Document;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * Loads text documents from a directory into memory.
 * Each {@code .txt} file becomes one {@link Document}.
 */
public class DocumentLoader {

    private static final String TXT_EXTENSION = ".txt";

    /**
     * Reads every {@code .txt} file in the given directory.
     *
     * @param directoryPath path to the folder containing documents
     * @return one Document per .txt file
     * @throws IllegalArgumentException if the path is not a readable directory
     */
    public List<Document> loadFromDirectory(String directoryPath) {
        Path directory = Path.of(directoryPath);
        if (!Files.isDirectory(directory)) {
            throw new IllegalArgumentException("Not a directory: " + directoryPath);
        }

        try (Stream<Path> files = Files.list(directory)) {
            return files
                    .filter(path -> path.toString().endsWith(TXT_EXTENSION))
                    .map(this::readDocument)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to list directory: " + directoryPath, e);
        }
    }

    private Document readDocument(Path path) {
        try {
            String content = Files.readString(path);
            return new Document(path.getFileName().toString(), content);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read file: " + path, e);
        }
    }
}