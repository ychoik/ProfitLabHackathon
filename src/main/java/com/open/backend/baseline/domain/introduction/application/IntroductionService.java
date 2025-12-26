package com.open.backend.baseline.domain.introduction.application;

import com.open.backend.baseline.common.exception.NotFoundException;
import com.open.backend.baseline.domain.introduction.domain.CreateIntroductionSpec;
import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.open.backend.baseline.domain.introduction.domain.IntroductionStatus;
import com.open.backend.baseline.domain.introduction.domain.IntroductionVisibility;
import com.open.backend.baseline.domain.introduction.infra.IntroductionRepository;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class IntroductionService {

    private final IntroductionRepository introductionRepository;
    private final MemberRepository memberRepository;

    /**
     * Register a new introduction
     */
    public RegisterIntroductionResult registerIntroduction(RegisterIntroductionCommand command) {
        Member member = memberRepository.findById(command.memberId())
                .orElseThrow(() -> new NotFoundException("Member not found with id: " + command.memberId()));

        Introduction introduction = new Introduction(
                new CreateIntroductionSpec(
                        member
//                        ,
//                        command.title(),
//                        command.content(),
//                        command.visibility() != null ? command.visibility() : IntroductionVisibility.PRIVATE,
//                        command.status() != null ? command.status() : IntroductionStatus.DRAFT,
//                        command.tags()
                )
        );

        Introduction saved = introductionRepository.save(introduction);
        return new RegisterIntroductionResult(saved.getIntroductionId());
    }

    /**
     * Get a specific introduction
     */
    @Transactional(readOnly = true)
    public IntroductionDto getIntroduction(Long memberId, Long introductionId) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(introductionId, memberId)
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + introductionId));
        return IntroductionDto.from(introduction);
    }

    /**
     * Get all introductions for a member
     */
    @Transactional(readOnly = true)
    public List<IntroductionDto> getIntroductionsByMember(Long memberId) {
        List<Introduction> introductions = introductionRepository.findByMember_Id(memberId);
        return introductions.stream()
                .map(IntroductionDto::from)
                .toList();
    }

    /**
     * Get paginated introductions
     */
    @Transactional(readOnly = true)
    public Page<IntroductionDto> getIntroductionsByMember(Long memberId, Pageable pageable) {
        Page<Introduction> page = introductionRepository.findByMember_Id(memberId, pageable);
        return page.map(IntroductionDto::from);
    }

    /**
     * Modify an introduction
     */
    public void modifyIntroduction(ModifyIntroductionCommand command) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(command.introductionId(), command.memberId())
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + command.introductionId()));

        introduction.modifyIntroduction(
                command.title(),
                command.content(),
                command.visibility(),
                command.status(),
                command.tags()
        );
    }

    /**
     * Delete an introduction
     */
    public void deleteIntroduction(Long memberId, Long introductionId) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(introductionId, memberId)
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + introductionId));

        introductionRepository.delete(introduction);
    }

    /**
     * Publish an introduction
     */
    public void publishIntroduction(Long memberId, Long introductionId) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(introductionId, memberId)
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + introductionId));

        introduction.publish();
    }

    /**
     * Change introduction visibility
     */
    public void changeIntroductionVisibility(Long memberId, Long introductionId, IntroductionVisibility visibility) {
        Introduction introduction = introductionRepository
                .findByIntroductionIdAndMember_Id(introductionId, memberId)
                .orElseThrow(() -> new NotFoundException(
                        "Introduction not found with id: " + introductionId));

        introduction.changeVisibility(visibility);
    }

    // Command records
    public record RegisterIntroductionCommand(
            Long memberId
//            String title,
//            String content,
//            IntroductionVisibility visibility,
//            IntroductionStatus status,
//            List<String> tags
    ) {
    }

    public record RegisterIntroductionResult(Long introductionId) {
    }

    public record ModifyIntroductionCommand(
            Long memberId,
            Long introductionId,
            String title,
            String content,
            IntroductionVisibility visibility,
            IntroductionStatus status,
            List<String> tags
    ) {
    }
}
