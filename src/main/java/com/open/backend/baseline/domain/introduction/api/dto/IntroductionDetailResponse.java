package com.open.backend.baseline.domain.introduction.api.dto;

import java.util.List;

public record IntroductionDetailResponse(
        String introductionId,
        String status,
        String targetAudience,
        String tone,
        String length,
        List<IntroductionSection> sections,
        String generatedAt,
        String completedAt
) {}
