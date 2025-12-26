package com.open.backend.baseline.domain.agent.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestRepository;
import com.open.backend.baseline.domain.introduction.application.IntroductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiPromptRequestExecutor {

    private final AiPromptRequestRepository requestRepository;
    private final ChatClient simpleChatClient;
    private final ObjectMapper objectMapper;
    private final ApplicationEventPublisher publisher;
    private final IntroductionService introductionService;


    @Transactional
    public void execute(Long requestId) {
        AiPromptRequest req = requestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalStateException("AiPromptRequest not found: " + requestId));

        if (!req.isRunning()) {
            // 이미 취소되었거나 다른 상태면 아무것도 안 함
            return;
        }

        try {
            String userPrompt = renderUserPrompt(req);

            var result = simpleChatClient.prompt()
                    .system(req.getSystemPromptText())
                    .user(userPrompt)
                    .call()
                    .entity(IntroductionGenerationResult.class);

            req.complete(toMap(result), result.toString());
            publisher.publishEvent(IntroductionGenerationCompleteEvent.from(result, req.getMemberId(), req.getIntroductionId()));
        } catch (Exception e) {
            req.fail(safeMessage(e));
        }
    }

    private String renderUserPrompt(AiPromptRequest req) {
        String text = req.getUserPromptText();

        if (text.contains("{{PROFILE_JSON}}")) {
            String json = toPrettyJson(req.getProfileSnapshot());
            return text.replace("{{PROFILE_JSON}}", json);
        }
        return text;
    }

    public Map<String, Object> toMap(Object value) {
        return objectMapper.convertValue(value, Map.class);
    }

    private String toPrettyJson(Object o) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(o);
        } catch (JsonProcessingException e) {
            return String.valueOf(o);
        }
    }

    private String safeMessage(Exception e) {
        String msg = e.getMessage();
        if (msg == null || msg.isBlank()) msg = e.getClass().getSimpleName();
        return msg.length() > 2000 ? msg.substring(0, 2000) : msg;
    }
}
