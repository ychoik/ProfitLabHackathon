package com.open.backend.baseline.domain.profile.api.dto;

public record ModifySectionRequest(
        String name,
        String description,
        String hiddenDescription,
        Integer sortOrder
) {
}
