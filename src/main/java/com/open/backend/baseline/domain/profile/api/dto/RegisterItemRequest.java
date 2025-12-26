package com.open.backend.baseline.domain.profile.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record RegisterItemRequest(
        @NotEmpty String name,
        String description,
        String hiddenDescription,
        Integer sortOrder,
        @NotNull Map<String, Object> content
) {
}
