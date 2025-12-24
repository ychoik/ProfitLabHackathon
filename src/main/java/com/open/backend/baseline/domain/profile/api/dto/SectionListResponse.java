package com.open.backend.baseline.domain.profile.api.dto;

import java.util.List;

public record SectionListResponse(List<SectionInfo> sections) {
    public record SectionInfo(
            Long sectionId,
            String sectionType,
            String name,
            String description,
            String hiddenDescription,
            Integer sortOrder,
            Integer itemCount
    ) {
    }
}
