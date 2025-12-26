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

    public Long requestGeneration(Long memberId,
                                  String aiProvider,
                                  String aiModel,
                                  String systemPrompt,
                                  String userPrompt) {
        ProfileDto profile = profileService.getProfile(memberId);
        AiPromptRequest promptRequest = new AiPromptRequest(
                memberId,
                toMap(profile),
                aiProvider,
                aiModel,
                systemPrompt,
                userPrompt
        );
        return aiPromptRequestRepository.save(promptRequest).getId();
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
}
