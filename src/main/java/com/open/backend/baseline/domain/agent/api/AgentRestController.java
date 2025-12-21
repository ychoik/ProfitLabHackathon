package com.open.backend.baseline.domain.agent.api;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/agents")
@RequiredArgsConstructor
public class AgentRestController {

    private final ChatClient chatClient;


    @GetMapping
    public String ask(@RequestParam String q) {
//        return chatClient.prompt()
//                .user(q)
//                .call()
//                .content();
        return "Hello: " + q; // 임시 응답
    }

}
