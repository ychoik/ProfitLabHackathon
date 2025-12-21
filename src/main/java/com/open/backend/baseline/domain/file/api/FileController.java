package com.open.backend.baseline.domain.file.api;

import com.open.backend.baseline.domain.file.application.FileService;
import com.open.backend.baseline.domain.file.domain.FileStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.open.backend.baseline.domain.file.api.FilePolicyUtils.toInputStream;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
class FileController {

    private final FileService fileService;
    private final FileStorage storage;


    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    UploadResponse upload(@RequestPart("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Empty file");
        }
        return uploadSingle(file);
    }

    @PostMapping(value = "/bulk", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    List<UploadResponse> uploadBulk(@RequestPart("files") List<MultipartFile> files) {
        if (files.isEmpty()) {
            throw new IllegalArgumentException("No files uploaded");
        }

        return files.stream().map(file -> {
            if (file.isEmpty()) {
                throw new IllegalArgumentException("One of the files is empty");
            }
            return uploadSingle(file);
        }).toList();
    }

    @GetMapping("/{publicId}")
    ResponseEntity<InputStreamResource> download(@PathVariable String publicId) {
        var meta = fileService.getByPublicId(publicId);
        var in = storage.open(meta.getStorageKey());

        String encodedFilename = URLEncoder.encode(meta.getOriginalFilename(), StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(meta.getContentType()))
                .contentLength(meta.getSizeBytes())
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename*=UTF-8''" + encodedFilename)
                .body(new InputStreamResource(in));
    }

    @DeleteMapping("/{publicId}")
    void delete(@PathVariable String publicId) {
        fileService.deleteByPublicId(publicId);
    }

    private UploadResponse uploadSingle(MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Empty file");
        }

        String contentType = file.getContentType() != null ? file.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE;

        var saved = fileService.upload(new FileStorage.StoreCommand(
                file.getOriginalFilename(),
                contentType,
                file.getSize(),
                toInputStream(file)
        ));

        return new UploadResponse(
                saved.getPublicId(),
                saved.getOriginalFilename(),
                saved.getContentType(),
                saved.getSizeBytes()
        );
    }

    record UploadResponse(
            String publicId,
            String originalFilename,
            String contentType,
            long sizeBytes
    ) {
    }

}
