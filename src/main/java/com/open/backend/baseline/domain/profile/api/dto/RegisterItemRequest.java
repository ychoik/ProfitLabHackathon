package com.open.backend.baseline.domain.profile.api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record RegisterItemRequest(
        @NotEmpty String title,
        String hiddenDescription,
        Integer sortOrder,
        @NotNull Object content
) {
}
