package com.open.backend.baseline.domain.introduction.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.common.exception.NotFoundException;
import com.open.backend.baseline.domain.introduction.domain.*;
import com.open.backend.baseline.domain.introduction.infra.IntroductionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class IntroductionItemService {

    private final IntroductionRepository introductionRepository;
    private final IntroductionDomainService introductionDomainService;

    /**
     * Add items to an introduction section
     */
    public RegisterItemResult registerItems(RegisterItemCommand command) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(command.introductionId(), command.memberId())
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + command.introductionId()));

        IntroductionSection section = introduction.getSections().stream()
                .filter(s -> s.getIntroductionSectionId().equals(command.sectionId()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException(
                        "Introduction section not found with id: " + command.sectionId()));

        introductionDomainService.addIntroductionItem(section, command.specs());
        introductionRepository.save(introduction);

        List<Long> itemIds = section.getItems().stream()
                .skip(section.getItems().size() - command.specs().size())
                .map(IntroductionItem::getIntroductionItemId)
                .toList();

        return new RegisterItemResult(itemIds);
    }

    public record RegisterItemCommand(
            Long memberId,
            Long introductionId,
            Long sectionId,
            List<CreateIntroductionItemSpec> specs
    ) {}

    public record RegisterItemResult(List<Long> itemIds) {}
}
