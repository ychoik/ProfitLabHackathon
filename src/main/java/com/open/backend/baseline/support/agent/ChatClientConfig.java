package com.open.backend.baseline.support.agent;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean(name = "ragChatClient")
    ChatClient ragChatClient(ChatClient.Builder builder,
                             VectorStore vectorStore) {
        var system = """
                        너는 해커톤 서버의 기술문서 Q&A 봇이다.
                        주어진 컨텍스트에 근거해서만 답해라.
                        컨텍스트에 없으면 '문서에서 찾지 못했다'고 말해라.
                """;
        return builder
                .defaultSystem(system)
                .defaultAdvisors(
                        SimpleLoggerAdvisor.builder().build()
                        , QuestionAnswerAdvisor.builder(vectorStore).build()
                )
                .build();
    }

    @Bean(name = "simpleChatClient")
    ChatClient simpleChatClient(ChatClient.Builder builder) {
        return builder.build();
    }

}
