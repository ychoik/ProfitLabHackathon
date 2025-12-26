package com.open.backend.baseline.domain.introduction.api.dto;

import java.util.List;

public record IntroductionListResponse(
        List<IntroductionSummary> introductions,
        PaginationInfo pagination
) {}
