package com.open.backend.baseline.domain.introduction.application;

import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.open.backend.baseline.domain.introduction.domain.IntroductionSectionType;
import com.open.backend.baseline.domain.introduction.domain.IntroductionStatus;
import com.open.backend.baseline.domain.introduction.domain.IntroductionVisibility;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record IntroductionDto(
        Long introductionId,
        Long memberId,
        String title,
        String content,
        String qrCode,
        IntroductionVisibility visibility,
        IntroductionStatus status,
        List<String> tags,
        List<SectionInfo> sections,
        Instant createdAt,
        Instant updatedAt
) {
    public record SectionInfo(
            Long sectionId,
            IntroductionSectionType sectionType,
            String name,
            String description,
            Integer sortOrder,
            List<ItemInfo> items
    ) {
    }

    public record ItemInfo(
            Long itemId,
            String name,
            String description,
            Integer sortOrder,
            Map<String, Object> content
    ) {
    }

    public static IntroductionDto from(Introduction introduction) {
        List<SectionInfo> sectionInfos = introduction.getSections().stream()
                .map(section -> new SectionInfo(
                        section.getIntroductionSectionId(),
                        section.getSectionType(),
                        section.getName(),
                        section.getDescription(),
                        section.getSortOrder(),
                        section.getItems().stream()
                                .map(item -> new ItemInfo(
                                        item.getIntroductionItemId(),
                                        item.getName(),
                                        item.getDescription(),
                                        item.getSortOrder(),
                                        item.getContent()
                                ))
                                .toList()
                ))
                .toList();

        return new IntroductionDto(
                introduction.getIntroductionId(),
                introduction.getMember().getId(),
                introduction.getTitle(),
                introduction.getContent(),
                introduction.getQrCode(),
                introduction.getVisibility(),
                introduction.getStatus(),
                introduction.getTags(),
                sectionInfos,
                introduction.getCreatedAt(),
                introduction.getUpdatedAt()
        );
    }
}
