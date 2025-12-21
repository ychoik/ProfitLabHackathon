package com.open.backend.baseline.domain.file.api;

import com.open.backend.baseline.domain.file.application.FileService;
import com.open.backend.baseline.domain.file.domain.FileStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static com.open.backend.baseline.domain.file.api.FilePolicyUtils.toInputStream;
import static com.open.backend.baseline.domain.file.api.FilePolicyUtils.validateImage;

@RestController
@RequestMapping("/api/v1/images")
@RequiredArgsConstructor
class ImageController {

    private final FileService fileService;


    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    List<UploadImageResponse> uploadImages(@RequestPart("images") List<MultipartFile> files) {
        return files.stream()
                .map(this::uploadSingleImage)
                .toList();
    }

    private UploadImageResponse uploadSingleImage(MultipartFile file) {
        validateImage(file);
        var saved = fileService.upload(new FileStorage.StoreCommand(
                file.getOriginalFilename(),
                file.getContentType() != null ? file.getContentType() : MediaType.APPLICATION_OCTET_STREAM_VALUE,
                file.getSize(),
                toInputStream(file)
        ));
        return new UploadImageResponse(
                saved.getPublicId(),
                "/api/v1/files/" + saved.getPublicId(),
                saved.getOriginalFilename(),
                saved.getContentType(),
                saved.getSizeBytes()
        );
    }

    public record UploadImageResponse(
            String publicId,
            String downloadUrl,
            String originalFilename,
            String contentType,
            long sizeBytes
    ) {
    }

}
