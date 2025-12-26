package com.open.backend.baseline.domain.introduction.application;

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
public class IntroductionSectionService {

    private final IntroductionRepository introductionRepository;
    private final IntroductionDomainService introductionDomainService;

    /**
     * Add sections to an introduction
     */
    public RegisterSectionResult registerSections(RegisterSectionCommand command) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(command.introductionId(), command.memberId())
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + command.introductionId()));

        introductionDomainService.addIntroductionSection(introduction, command.specs());
        introductionRepository.save(introduction);

        List<Long> sectionIds = introduction.getSections().stream()
                .map(IntroductionSection::getIntroductionSectionId)
                .toList();

        return new RegisterSectionResult(sectionIds);
    }

    public record RegisterSectionCommand(
            Long memberId,
            Long introductionId,
            List<CreateIntroductionSectionSpec> specs
    ) {}

    public record RegisterSectionResult(List<Long> sectionIds) {}
}
