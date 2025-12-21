package com.open.backend.baseline.domain.file.application;

import com.open.backend.baseline.domain.file.domain.FileObject;
import com.open.backend.baseline.domain.file.domain.FileStorage;
import com.open.backend.baseline.domain.file.infra.FileObjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileStorage fileStorage;
    private final FileObjectRepository repository;


    @Transactional
    public FileObject upload(FileStorage.StoreCommand command) {
        var stored = fileStorage.store(command);

        String publicId = UUID.randomUUID().toString().replace("-", "");
        FileObject entity = new FileObject(
                command.originalFilename(),
                command.contentType(),
                command.sizeBytes(),
                stored.storageKey(),
                publicId
        );
        return repository.save(entity);
    }

    @Transactional(readOnly = true)
    public FileObject getByPublicId(String publicId) {
        return repository.findByPublicId(publicId)
                .orElseThrow(() -> new IllegalArgumentException("File not found: " + publicId));
    }

    @Transactional
    public void deleteByPublicId(String publicId) {
        FileObject file = getByPublicId(publicId);
        fileStorage.delete(file.getStorageKey());
        repository.delete(file);
    }

}
