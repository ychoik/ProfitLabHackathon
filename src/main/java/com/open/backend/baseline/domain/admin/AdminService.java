package com.open.backend.baseline.domain.admin;

import com.open.backend.baseline.domain.agent.application.IntroductionAiService;
import com.open.backend.baseline.domain.introduction.application.GenerateIntroductionService;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import com.open.backend.baseline.domain.profile.application.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AdminService {

    private final MemberRepository memberRepository;
    private final IntroductionAiService introductionAiService;
    private final GenerateIntroductionService generateIntroductionService;
    private final ProfileService profileService;

    public List<MemberListDto> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(m -> {
                    return new MemberListDto(
                            m.getId(),
                            m.getName()
                    );
                })
                .toList();
    }

    public MemberDetailDto getMemberDetail(Long memberId) {
        var member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with id: " + memberId));

        return new MemberDetailDto(
                member.getId(),
                member.getName()
        );
    }

    public Long requestIntroductionGeneration(GenerateIntroductionCommand command) {
        return generateIntroductionService.requestGeneration(
                command.memberId(),
                "UpStageAI",
                "solar-pro2",
                command.systemPrompt(),
                command.userPrompt()
        );
    }

    public String generateIntroduction(Long memberId) {
        var profileDto = profileService.getProfile(memberId);
        return introductionAiService.restructureProfile(profileDto);
    }


    public record MemberListDto(
            Long memberId,
            String name
    ) {
    }

    public record MemberDetailDto(
            Long memberId,
            String name
    ) {
    }

    public record GenerateIntroductionCommand(
            Long memberId,
            String systemPrompt,
            String userPrompt
    ) {
    }

    public record GenerateIntroductionResponse(
            Long memberId,
            String systemPrompt,
            String userPrompt
    ) {
    }

}
