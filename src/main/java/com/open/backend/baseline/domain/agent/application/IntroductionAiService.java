package com.open.backend.baseline.domain.agent.application;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.open.backend.baseline.domain.profile.application.ProfileDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class IntroductionAiService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public IntroductionAiService(@Qualifier("simpleChatClient") ChatClient chatClient, ObjectMapper objectMapper) {
        this.chatClient = chatClient;
        this.objectMapper = objectMapper;
    }

    public String restructureProfile(ProfileDto profileView) {
        String profileJson = toPrettyJson(profileView);

        String systemPrompt = """
                너는 채용/네트워킹용 프로필 편집자다.
                입력으로 주어진 프로필 데이터를 읽고, 사람이 보기 좋은 형식으로 재구성하라.
                
                규칙:
                - 출력은 Markdown으로 작성한다.
                - 섹션 순서는 입력의 sortOrder 기준을 따른다. (이미 정렬되어 있을 수도 있다)
                - 아이템도 sortOrder 기준을 따른다.
                - 과장/추측 금지. 입력에 없는 내용은 만들지 않는다.
                - 문장을 간결하게 다듬되, 의미를 바꾸지 않는다.
                - 링크/스킬/경력 등은 가능한 한 스캔하기 쉬운 bullet로 정리한다.
                - content(json)의 값은 사람이 읽기 좋게 핵심만 풀어서 표현하되, 누락이 생기면 안 된다.
                """;

        String userPrompt = """
                아래 JSON은 프로필 원본 데이터다. 이 데이터를 기반으로 "보기 좋게 재구성된 프로필"을 만들어줘.
                
                [PROFILE_JSON]
                %s
                """.formatted(profileJson);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(userPrompt)
                .call()
                .content();
    }

    private String toPrettyJson(Object value) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(value);
        } catch (JsonProcessingException e) {
            return String.valueOf(value);
        }
    }

}
