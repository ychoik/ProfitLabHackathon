package com.open.backend.baseline.domain.profile.api.dto;

import java.util.List;

public record ItemListResponse(List<ItemInfo> items) {
    public record ItemInfo(
            Long itemId,
            Long sectionId,
            String title,
            String hiddenDescription,
            Object content,
            Integer sortOrder
    ) {
    }
}
