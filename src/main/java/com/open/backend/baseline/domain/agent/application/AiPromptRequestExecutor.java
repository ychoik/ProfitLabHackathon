package com.open.backend.baseline.domain.agent.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class AiPromptRequestExecutor {

    private final AiPromptRequestRepository requestRepository;
    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public AiPromptRequestExecutor(
            AiPromptRequestRepository requestRepository,
            @Qualifier("simpleChatClient") ChatClient chatClient,
            ObjectMapper objectMapper
    ) {
        this.requestRepository = requestRepository;
        this.chatClient = chatClient;
        this.objectMapper = objectMapper;
    }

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

            String content = chatClient.prompt()
                    .system(req.getSystemPromptText())
                    .user(userPrompt)
                    .call()
                    .content();

//            String content = response.getContent();
//            var chatResponse = response.chatResponse();

            Map<String, Object> snapshot = Map.of(
                    "content", content
            );

            req.complete(snapshot, content);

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
