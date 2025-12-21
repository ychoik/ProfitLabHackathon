package com.open.backend.baseline.domain.file.domain;

import java.io.InputStream;

public interface FileStorage {

    StoredFile store(StoreCommand command);

    InputStream open(String storageKey);

    void delete(String storageKey);

    record StoreCommand(
            String originalFilename,
            String contentType,
            long sizeBytes,
            InputStream inputStream
    ) {
    }

    record StoredFile(
            String storageKey
    ) {
    }

}
