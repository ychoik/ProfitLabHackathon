package com.open.backend.baseline.domain.file.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "file_object")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class FileObject extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 260)
    private String originalFilename;

    @Column(nullable = false, length = 100)
    private String contentType;

    @Column(nullable = false)
    private long sizeBytes;

    @Column(nullable = false, unique = true, length = 500)
    private String storageKey;

    @Column(nullable = false, unique = true, length = 64)
    private String publicId;


    public FileObject(String originalFilename, String contentType, long sizeBytes, String storageKey, String publicId) {
        this.originalFilename = originalFilename;
        this.contentType = contentType;
        this.sizeBytes = sizeBytes;
        this.storageKey = storageKey;
        this.publicId = publicId;
    }

}
