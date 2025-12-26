package com.open.backend.baseline.domain.profile.domain;

public record CreateProfileSectionSpec(
        ProfileSectionType sectionType,
        String name,
        String description,
        String hiddenDescription,
        int sortOrder
) {
}
