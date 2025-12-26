package com.open.backend.baseline.domain.agent.application;

import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;

import java.time.Instant;
import java.util.Map;

public record AiPromptRequestDto(
        Long id,
        RequestStatus status,
        Long memberId,
        Map<String, Object> profileSnapshot,
        String systemPromptText,
        String userPromptText,
        String aiProvider,
        String modelName,
        Map<String, Object> resultSnapshot,
        String errorMessage,
        Instant requestedAt,
        Instant startedAt,
        Instant finishedAt
) {

    public static AiPromptRequestDto from(AiPromptRequest aiPromptRequest) {
        return new AiPromptRequestDto(
                aiPromptRequest.getId(),
                aiPromptRequest.getStatus(),
                aiPromptRequest.getMemberId(),
                aiPromptRequest.getProfileSnapshot(),
                aiPromptRequest.getSystemPromptText(),
                aiPromptRequest.getUserPromptText(),
                aiPromptRequest.getAiProvider(),
                aiPromptRequest.getModelName(),
                aiPromptRequest.getResultSnapshot(),
                aiPromptRequest.getErrorMessage(),
                aiPromptRequest.getRequestedAt(),
                aiPromptRequest.getStartedAt(),
                aiPromptRequest.getFinishedAt()
        );
    }

}
