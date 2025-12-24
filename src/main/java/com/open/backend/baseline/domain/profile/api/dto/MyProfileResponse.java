package com.open.backend.baseline.domain.profile.api.dto;

import java.util.List;

public record MyProfileResponse(
        Long memberId,
        List<MySectionInfo> sections
) {

    public record MySectionInfo(
            Long sectionId,
            String name,
            String description,
            String hiddenDescription,
            Integer sortOrder,
            List<MyItemInfo> items
    ) {
    }

    public record MyItemInfo(
            Long itemId,
            Long sectionId,
            String title,
            String hiddenDescription,
            Object content,
            Integer sortOrder
    ) {
    }

}
