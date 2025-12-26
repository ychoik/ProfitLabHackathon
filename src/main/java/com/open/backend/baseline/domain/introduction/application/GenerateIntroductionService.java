package com.open.backend.baseline.domain.introduction.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestRepository;
import com.open.backend.baseline.domain.profile.application.ProfileDto;
import com.open.backend.baseline.domain.profile.application.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Transactional
@RequiredArgsConstructor
public class GenerateIntroductionService {

    private final ProfileService profileService;
    private final ObjectMapper objectMapper;
    private final AiPromptRequestRepository aiPromptRequestRepository;
    private final IntroductionService introductionService;

    // FIXME: 상수화
    private final String systemPrompt = """
            당신은 뛰어난 자기소개서 작성 전문가입니다. 주어진 사용자의 프로필 정보를 바탕으로 창의적이고 매력적인 자기소개서를 작성합니다. 자기소개서는 전문적이면서도 개인적인 터치를 포함해야 하며, 사용자의 강점과 경험을 강조해야 합니다.
            """;
    private final String userPrompt = """
            다음은 사용자의 프로필 정보입니다:
            {{PROFILE_JSON}}
            
            """;

    // Admin용
    public GenerateIntroductionResult requestGeneration(Long memberId,
                                                        String aiProvider,
                                                        String aiModel,
                                                        String systemPrompt,
                                                        String userPrompt) {
        ProfileDto profile = profileService.getProfile(memberId);
        Long introductionId = introductionService.registerIntroduction(new IntroductionService.RegisterIntroductionCommand(
                memberId
        )).introductionId();
        AiPromptRequest promptRequest = new AiPromptRequest(
                memberId,
                introductionId,
                toMap(profile),
                aiProvider,
                aiModel,
                systemPrompt,
                userPrompt
        );
        return new GenerateIntroductionResult(
                memberId, introductionId,
                aiPromptRequestRepository.save(promptRequest).getId()
        );
    }

    // 사용자용
    public GenerateIntroductionResult requestGeneration(Long memberId) {
        return requestGeneration(
                memberId,
                "UpStageAI",
                "solar-pro2",
                systemPrompt,
                userPrompt
        );
    }

    private Map<String, Object> toMap(Object value) {
        return objectMapper.convertValue(value, Map.class);
    }

    private String toPrettyJson(Object value) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(value);
        } catch (JsonProcessingException e) {
            return String.valueOf(value);
        }
    }

    public record GenerateIntroductionResult(
            Long memberId,
            Long introductionId,
            Long aiPromptRequestId
    ) {
    }

}
