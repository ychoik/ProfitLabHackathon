package com.open.backend.baseline.domain.introduction.api;

import com.open.backend.baseline.domain.introduction.application.IntroductionDto;
import com.open.backend.baseline.domain.introduction.application.IntroductionQueryService;
import com.open.backend.baseline.support.docs.ApiNotFoundResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
@Tag(name = "Introduction", description = "공유한 소개 조회")
public class IntroductionQueryRestController {

    private final IntroductionQueryService introductionQueryService;


    @GetMapping("/{introductionId}")
    @Operation(summary = "공유한 소개 조회")
    @ApiOkResponse
    @ApiNotFoundResponse
    public IntroductionDto getSharedIntroduction(@PathVariable Long introductionId) {
        return introductionQueryService.getIntroduction(introductionId);
    }

}
