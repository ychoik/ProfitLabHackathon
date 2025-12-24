package com.open.backend.baseline.domain.profile.api.dto;

public record RegisterSectionRequest(
        String sectionType,
        String name,
        String description,
        String hiddenDescription,
        Integer sortOrder
) {
}
