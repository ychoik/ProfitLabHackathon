package com.open.backend.baseline.domain.introduction.domain;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IntroductionDomainService {

    /**
     * Add sections to an Introduction
     */
    public void addIntroductionSection(Introduction introduction, List<CreateIntroductionSectionSpec> sectionSpecs) {
        for (CreateIntroductionSectionSpec sectionSpec : sectionSpecs) {
            introduction.addSection(new IntroductionSection(sectionSpec));
        }
    }

    /**
     * Add items to an IntroductionSection
     */
    public void addIntroductionItem(IntroductionSection section, List<CreateIntroductionItemSpec> itemSpecs) {
        for (CreateIntroductionItemSpec itemSpec : itemSpecs) {
            section.addItem(new IntroductionItem(itemSpec));
        }
    }
}
