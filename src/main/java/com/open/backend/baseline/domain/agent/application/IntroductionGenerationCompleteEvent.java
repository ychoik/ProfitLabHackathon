package com.open.backend.baseline.domain.agent.application;

import java.util.List;
import java.util.Map;

public record IntroductionGenerationCompleteEvent(Long memberId,
                                                  Long introductionId,
                                                  String title,
                                                  String content,
                                                  String reason,
                                                  List<String> tags,
                                                  List<SectionInfo> sections
) {
    public static IntroductionGenerationCompleteEvent from(
            IntroductionGenerationResult result, Long memberId, Long introductionId
    ) {
        return new IntroductionGenerationCompleteEvent(
                memberId,
                introductionId,
                result.title(),
                result.content(),
                result.reason(),
                result.tags(),
                result.sections().stream()
                        .map(SectionInfo::from)
                        .toList()
        );
    }


    public record SectionInfo(
            String sectionType,
            String name,
            String description,
            String sourceSection,
            String reason,
            Integer sortOrder,
            List<ItemInfo> items
    ) {
        public static SectionInfo from(
                IntroductionGenerationResult.SectionInfo sectionInfo
        ) {
            List<ItemInfo> itemInfos = sectionInfo.items().stream()
                    .map(ItemInfo::from)
                    .toList();

            return new SectionInfo(
                    sectionInfo.sectionType(),
                    sectionInfo.name(),
                    sectionInfo.description(),
                    sectionInfo.sourceSection(),
                    sectionInfo.reason(),
                    sectionInfo.sortOrder(),
                    itemInfos
            );
        }

    }

    public record ItemInfo(
            String name,
            String description,
            String reason,
            String sourceItem,
            Integer sortOrder,
            Map<String, Object> content
    ) {

        public static ItemInfo from(
                IntroductionGenerationResult.ItemInfo itemInfo
        ) {
            return new ItemInfo(
                    itemInfo.name(),
                    itemInfo.description(),
                    itemInfo.reason(),
                    itemInfo.sourceItem(),
                    itemInfo.sortOrder(),
                    itemInfo.content()
            );
        }
    }

}
