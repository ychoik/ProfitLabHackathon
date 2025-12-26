package com.open.backend.baseline.domain.introduction.api.dto;

public record IntroductionSummary(
        String introductionId,
        String status,
        String targetAudience,
        String tone,
        String length,
        String generatedAt,
        String completedAt
) {}
