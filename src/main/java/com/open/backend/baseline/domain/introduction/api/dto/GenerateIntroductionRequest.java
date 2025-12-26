package com.open.backend.baseline.domain.introduction.api.dto;

import java.util.List;

public record GenerateIntroductionRequest(
        String targetAudience,
        String tone,
        String length,
        List<String> includeSections
) {}
