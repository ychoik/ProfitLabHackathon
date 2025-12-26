package com.open.backend.baseline.domain.introduction.application;

import com.open.backend.baseline.domain.agent.application.IntroductionGenerationCompleteEvent;
import com.open.backend.baseline.domain.introduction.domain.*;
import com.open.backend.baseline.domain.introduction.infra.IntroductionRepository;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import com.open.backend.baseline.domain.shared.QrCodeGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class IntroductionEventHandler {

    private final IntroductionRepository introductionRepository;
    private final IntroductionDomainService introductionDomainService;
    private final MemberRepository memberRepository;
    private final QrCodeGenerator qrCodeGenerator;

    @Value("${app.server.frontend-base-url}")
    private String frontendBaseUrl;

    @EventListener
    public void handleIntroductionGenerationComplete(IntroductionGenerationCompleteEvent event) {
        log.info("Handling IntroductionGenerationCompleteEvent for introductionId: {}", event.introductionId());
        Member member = memberRepository.findById(event.memberId())
                .orElseThrow(() -> new IllegalArgumentException("Member not found with id: " + event.memberId()));
        Introduction introduction = introductionRepository.findById(event.introductionId())
                .orElseThrow(() -> new IllegalArgumentException("Introduction not found with id: " + event.introductionId()));

        List<CreateIntroductionSectionSpec> sectionSpecs = event.sections().stream()
                .map(section -> new CreateIntroductionSectionSpec(
                        IntroductionSectionType.CUSTOM,
                        section.name(),
                        section.description(),
                        section.sortOrder()
                ))
                .toList();

        introductionDomainService.addIntroductionSection(introduction, sectionSpecs);

        for (int i = 0; i < event.sections().size(); i++) {
            IntroductionGenerationCompleteEvent.SectionInfo sectionInfo = event.sections().get(i);
            IntroductionSection section = introduction.getSections().get(i);

            List<CreateIntroductionItemSpec> itemSpecs = sectionInfo.items().stream()
                    .map(item -> new CreateIntroductionItemSpec(
                            item.name(),
                            item.description(),
                            item.sortOrder(),
                            item.content()
                    ))
                    .toList();

            introductionDomainService.addIntroductionItem(section, itemSpecs);
        }

        //FIXME: 하드코딩 해결해야함
        String qrCodeUrl = qrCodeGenerator.generateQrCode("%s/card/%d".formatted(frontendBaseUrl, introduction.getIntroductionId()));
        introduction.publishWithQrCode(qrCodeUrl);

        introductionRepository.save(introduction);
    }
}
