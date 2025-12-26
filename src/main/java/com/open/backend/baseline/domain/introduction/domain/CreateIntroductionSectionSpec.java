package com.open.backend.baseline.domain.introduction.domain;

public record CreateIntroductionSectionSpec(
        IntroductionSectionType sectionType,
        String name,
        String description,
        int sortOrder
) {
}
