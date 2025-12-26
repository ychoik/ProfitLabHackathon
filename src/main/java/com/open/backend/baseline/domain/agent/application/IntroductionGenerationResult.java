package com.open.backend.baseline.domain.agent.application;

import java.util.List;
import java.util.Map;

public record IntroductionGenerationResult(
        String title,
        String content,
        String reason,
        List<String> tags,
        List<SectionInfo> sections
) {
    public record SectionInfo(
            String sectionType,
            String name,
            String description,
            String sourceSection,
            String reason,
            Integer sortOrder,
            List<ItemInfo> items
    ) {
    }

    public record ItemInfo(
            String name,
            String description,
            String reason,
            String sourceItem,
            Integer sortOrder,
            Map<String, Object> content
    ) {
    }

}
