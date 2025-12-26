package com.open.backend.baseline.domain.introduction.domain;

import java.util.Map;

public record CreateIntroductionItemSpec(
        String name,
        String description,
        int sortOrder,
        Map<String, Object> content
) {
}
