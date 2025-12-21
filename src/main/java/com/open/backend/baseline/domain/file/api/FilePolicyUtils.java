package com.open.backend.baseline.domain.file.api;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;
import java.util.Set;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class FilePolicyUtils {

    private static final int MAX_FILES = 10;
    private static final long MAX_BYTES_PER_FILE = 5L * 1024 * 1024; // 5MB
    private static final Set<String> ALLOWED_IMAGE_TYPES = Set.of(
            MediaType.IMAGE_JPEG_VALUE,
            MediaType.IMAGE_PNG_VALUE,
            "image/webp"
    );

    public static void validateFilesCount(List<MultipartFile> files) {
        if (files == null || files.isEmpty()) throw new IllegalArgumentException("No files");
        if (files.size() > MAX_FILES) throw new IllegalArgumentException("Too many files. max=" + MAX_FILES);
    }

    public static void validateSize(MultipartFile file) {
        if (file.getSize() > MAX_BYTES_PER_FILE) {
            throw new IllegalArgumentException("File too large. maxBytes=" + MAX_BYTES_PER_FILE);
        }
    }

    public static void validateImage(MultipartFile file) {
        if (file.isEmpty()) throw new IllegalArgumentException("Empty file");
        validateSize(file);

        String ct = file.getContentType();
        if (ct == null || !ALLOWED_IMAGE_TYPES.contains(ct)) {
            throw new IllegalArgumentException("Only images allowed. contentType=" + ct);
        }
    }

    public static InputStream toInputStream(MultipartFile file) {
        try {
            return file.getInputStream();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read multipart stream", e);
        }
    }

}
