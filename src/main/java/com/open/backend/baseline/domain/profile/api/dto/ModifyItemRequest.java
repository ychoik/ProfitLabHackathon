package com.open.backend.baseline.domain.profile.api.dto;

public record ModifyItemRequest(
        String title,
        String hiddenDescription,
        Object content,
        Integer sortOrder
) {
}
