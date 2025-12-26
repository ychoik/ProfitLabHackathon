package com.open.backend.baseline.domain.introduction.api;

import com.open.backend.baseline.domain.introduction.api.dto.GenerateIntroductionRequest;
import com.open.backend.baseline.domain.introduction.api.dto.GenerateIntroductionResponse;
import com.open.backend.baseline.domain.introduction.application.GenerateIntroductionService;
import com.open.backend.baseline.domain.introduction.application.IntroductionDto;
import com.open.backend.baseline.domain.introduction.application.IntroductionService;
import com.open.backend.baseline.support.docs.ApiBadRequestResponse;
import com.open.backend.baseline.support.docs.ApiNotFoundResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@RestController
@RequestMapping("/api/v1/introductions")
@RequiredArgsConstructor
@Tag(name = "Introduction", description = "소개 관리")
class IntroductionRestController {

    private final GenerateIntroductionService generateIntroductionService;
    private final IntroductionService introductionService;

    @PostMapping("/generate")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @Operation(
            summary = "[⭕] 소개 생성 요청 - 요청 접수만 처리, 생성 완료는 별도 처리",
            description = """
                    생성 시 status가 DRAFT로 시작하며, 생성 완료 후 PUBLISHED 상태 변경됩니다.
                    생성 후 별도 알림이나 콜백은 없으며, polling 방식으로 상태를 조회해야 합니다.
                    """
    )
    @ApiResponse(responseCode = "200", description = "소개 생성 요청 성공")
    @ApiBadRequestResponse
    GenerateIntroductionResponse generateIntroduction(@CurrentUser AuthenticatedUser user,
                                                      @RequestBody @Valid GenerateIntroductionRequest request) {
        return new GenerateIntroductionResponse(generateIntroductionService.requestGeneration(request.memberId()).introductionId());
    }

    @GetMapping("/{introductionId}")
    @Operation(summary = "[⭕] 소개 단건 조회")
    @ApiOkResponse
    @ApiNotFoundResponse
    IntroductionDto getIntroductionDetail(@CurrentUser AuthenticatedUser user,
                                          @PathVariable Long introductionId) {
        return introductionService.getIntroduction(user.getUserId(), introductionId);
    }

}
