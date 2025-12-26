package com.open.backend.baseline.domain.agent.api;

import com.open.backend.baseline.domain.file.application.FileService;
import com.open.backend.baseline.domain.file.domain.FileStorage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.content.Media;
import org.springframework.core.io.InputStreamResource;
import org.springframework.util.MimeType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/agents")
@RequiredArgsConstructor
public class AgentRestController {

    private final ChatClient ragChatClient;
    private final ChatClient simpleChatClient;

    private final FileService fileService;
    private final FileStorage storage;


    @GetMapping
    public String ask(@RequestParam String q) {
        return ragChatClient.prompt()
                .user(q)
                .call()
                .content();
//        return "Hello: " + q; // 임시 응답
    }

    @GetMapping("/simple")
    public String askSimple(@RequestParam String q,
                            @RequestParam String publicId) {
        var meta = fileService.getByPublicId(publicId);
        var in = storage.open(meta.getStorageKey());

        return simpleChatClient.prompt()
                .user(spec ->
                        spec.text(q)
                                .media(Media.builder()
                                        .mimeType(MimeType.valueOf(meta.getContentType()))
                                        .data(new InputStreamResource(in))
                                        .build())
                )
                .call()
                .content();
    }

    @GetMapping("/simple2")
    public ResultDto askSimple2(@RequestParam String q,
                                @RequestParam String publicId) {
        var meta = fileService.getByPublicId(publicId);
        var in = storage.open(meta.getStorageKey());

        String t = """
                {
                  "memberId": 1,
                  "sections": [
                    {
                      "name": "기본 정보",
                      "items": [
                        {
                          "title": "PostgreSQL",
                          "itemId": 1,
                          "content": {
                            "tags": [
                              "daatabase",
                              "backend"
                            ],
                            "proficiency": "advanced",
                            "yearsOfExperience": 2
                          },
                          "sectionId": 1,
                          "sortOrder": 1,
                          "hiddenDescription": "데이터베이스 기술"
                        }
                      ],
                      "sectionId": 1,
                      "sortOrder": 1,
                      "description": "이름, 연락처, 소개 등",
                      "hiddenDescription": "사용자 기본 정보 섹션"
                    }
                  ]
                }
                """;

        return simpleChatClient.prompt()
                .user("""
                        
                        다음 정보를 가지고 내 소개글을 작성해줘.
                        
                        ---
                        
                        %s
                        
                        """.formatted(t))
                .call()
                .entity(ResultDto.class);
    }

    @Getter
    public static class ResultDto {
        private String shortIntroduction;
        private String longIntroduction;
        private TagList tagList;
    }

    @Getter
    public static class TagList {
        List<Tag> tags;
    }

    @Getter
    public static class Tag {
        private String name;
        private String description;
    }

}
