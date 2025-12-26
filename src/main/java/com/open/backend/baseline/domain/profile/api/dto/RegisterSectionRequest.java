package com.open.backend.baseline.domain.profile.api.dto;

import com.open.backend.baseline.domain.profile.domain.ProfileSectionType;

public record RegisterSectionRequest(
        ProfileSectionType sectionType,
        String name,
        String description,
        String hiddenDescription,
        Integer sortOrder
) {
}
