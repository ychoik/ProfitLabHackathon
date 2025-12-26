package com.open.backend.baseline.domain.profile.domain;

import java.util.Map;

public record CreateProfileItemSpec(
        String name,
        String description,
        String hiddenDescription,
        int sortOrder,
        Map<String, Object> content
) {
}
