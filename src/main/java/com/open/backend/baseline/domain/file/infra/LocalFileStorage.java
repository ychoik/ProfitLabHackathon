package com.open.backend.baseline.domain.file.infra;

import com.open.backend.baseline.domain.file.domain.FileStorage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

@Component
public class LocalFileStorage implements FileStorage {

    private final Path rootDir;

    public LocalFileStorage(@Value("${app.file.storage.local-root:./storage}") String localRoot) {
        this.rootDir = Paths.get(localRoot).toAbsolutePath().normalize();
    }

    @Override
    public StoredFile store(StoreCommand command) {
        try {
            Files.createDirectories(rootDir);

            String ext = extractExtension(command.originalFilename());
            String key = "files/" + UUID.randomUUID() + (ext.isBlank() ? "" : "." + ext);

            Path target = rootDir.resolve(key).normalize();
            Files.createDirectories(target.getParent());

            try (InputStream in = command.inputStream();
                 OutputStream out = Files.newOutputStream(target, StandardOpenOption.CREATE_NEW)) {
                in.transferTo(out);
            }

            return new StoredFile(key);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to store file locally", e);
        }
    }

    @Override
    public InputStream open(String storageKey) {
        try {
            Path target = rootDir.resolve(storageKey).normalize();
            return Files.newInputStream(target, StandardOpenOption.READ);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to open stored file: " + storageKey, e);
        }
    }

    @Override
    public void delete(String storageKey) {
        try {
            Path target = rootDir.resolve(storageKey).normalize();
            Files.deleteIfExists(target);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to delete stored file: " + storageKey, e);
        }
    }

    private static String extractExtension(String name) {
        if (name == null) return "";
        int i = name.lastIndexOf('.');
        if (i < 0 || i == name.length() - 1) return "";
        return name.substring(i + 1);
    }

}
