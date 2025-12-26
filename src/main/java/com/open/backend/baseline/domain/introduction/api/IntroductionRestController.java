package com.open.backend.baseline.domain.introduction.api;

import com.open.backend.baseline.domain.introduction.api.dto.*;
import com.open.backend.baseline.support.docs.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/introductions")
@RequiredArgsConstructor
@Tag(name = "Introduction", description = "소개 관리")
class IntroductionRestController {

    @PostMapping("/generate")
    @Operation(summary = "소개 생성 요청")
    @ApiResponse(responseCode = "200", description = "소개 생성 요청 성공")
    @ApiBadRequestResponse
    GenerateIntroductionResponse generateIntroduction(@RequestBody @Valid GenerateIntroductionRequest request) {
        return new GenerateIntroductionResponse("intro_001", "processing");
    }

    @GetMapping
    @Operation(summary = "소개 목록 조회")
    @ApiOkResponse
    IntroductionListResponse listIntroductions(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer size,
            @RequestParam(required = false) String status) {
        return new IntroductionListResponse(
                List.of(
                        new IntroductionSummary("intro_002", "completed", "해커톤 팀원",
                                "casual", "medium", "2025-01-15T14:00:00Z", "2025-01-15T14:00:30Z"),
                        new IntroductionSummary("intro_001", "completed", "채용 담당자",
                                "professional", "long", "2025-01-14T10:00:00Z", "2025-01-14T10:01:00Z")
                ),
                new PaginationInfo(1, 1, 2, 10)
        );
    }

    @GetMapping("/{introductionId}")
    @Operation(summary = "소개 단건 조회")
    @ApiOkResponse
    @ApiNotFoundResponse
    IntroductionDetailResponse getIntroductionDetail(@PathVariable String introductionId) {
        return new IntroductionDetailResponse("intro_002", "completed",
                "해커톤 팀원", "casual", "medium",
                List.of(
                        new IntroductionSection("sect_002", "techStack", "기술 스택", 1,
                                List.of(
                                        new IntroductionItem("item_001", "백엔드: Java 21 + Spring Boot 3",
                                                Map.of("description", "2년간 Spring 생태계에서 RESTful API 개발 경험"), 1)
                                ))
                ),
                "2025-01-15T14:00:00Z", "2025-01-15T14:00:30Z"
        );
    }

    @DeleteMapping("/{introductionId}")
    @Operation(summary = "소개 삭제")
    @ApiOkResponse
    @ApiNotFoundResponse
    void deleteIntroduction(@PathVariable String introductionId) {
        // No-op for mock
    }

}
