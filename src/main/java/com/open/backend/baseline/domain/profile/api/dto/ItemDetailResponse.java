package com.open.backend.baseline.domain.profile.api.dto;

public record ItemDetailResponse(
        Long itemId,
        Long sectionId,
        String title,
        String hiddenDescription,
        Object content,
        Integer sortOrder
) {}
