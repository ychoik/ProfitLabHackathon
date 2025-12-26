package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.domain.profile.domain.Profile;

import java.util.List;

public record ProfileDto(
        Long memberId,
        List<SectionInfo> sections
) {
    public record SectionInfo(
            Long sectionId,
            String name,
            String description,
            String hiddenDescription,
            Integer sortOrder,
            List<ItemInfo> items
    ) {
    }

    public record ItemInfo(
            Long itemId,
            Long sectionId,
            String title,
            String hiddenDescription,
            Object content,
            Integer sortOrder
    ) {
    }

    public static ProfileDto from(Profile profile) {
        List<SectionInfo> sectionInfos = profile.getSections().stream()
                .map(section -> new SectionInfo(
                        section.getProfileSectionId(),
                        section.getName(),
                        section.getDescription(),
                        section.getHiddenDescription(),
                        section.getSortOrder(),
                        section.getItems().stream()
                                .map(item -> new ItemInfo(
                                        item.getProfileItemId(),
                                        section.getProfileSectionId(),
                                        item.getName(),
                                        item.getHiddenDescription(),
                                        item.getContent(),
                                        item.getSortOrder()
                                ))
                                .toList()
                ))
                .toList();

        return new ProfileDto(
                profile.getMember().getId(),
                sectionInfos
        );
    }

}
