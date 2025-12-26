package com.open.backend.baseline.domain.introduction.api.dto;

import java.util.List;

public record IntroductionSection(
        String sectionId,
        String sectionType,
        String name,
        Integer order,
        List<IntroductionItem> items
) {}
