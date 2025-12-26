package com.open.backend.baseline.domain.admin;

import com.open.backend.baseline.domain.agent.application.AiPromptRequestDto;
import com.open.backend.baseline.domain.agent.application.AiPromptRequestQueryService;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestListViewDto;
import com.open.backend.baseline.domain.introduction.application.IntroductionDto;
import com.open.backend.baseline.domain.introduction.application.IntroductionListViewDto;
import com.open.backend.baseline.domain.profile.application.ProfileDto;
import com.open.backend.baseline.domain.profile.application.ProfileService;
import com.open.backend.baseline.domain.shared.PageResponse;
import com.open.backend.baseline.support.docs.ApiBadRequestResponse;
import com.open.backend.baseline.support.docs.ApiNotFoundResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@Tag(name = "Admin", description = "관리자")
public class AdminRestController {

    private final AdminService adminService;
    private final ProfileService profileService;
    private final AiPromptRequestQueryService aiPromptRequestQueryService;


    @GetMapping("/members")
    @Operation(summary = "모든 회원 목록 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    List<AdminService.MemberListDto> getAllMembers() {
        return adminService.getAllMembers();
    }

    @GetMapping("/members/{memberId}")
    @Operation(summary = "회원 단건 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    AdminService.MemberDetailDto getAllMembers(@PathVariable Long memberId) {
        return adminService.getMemberDetail(memberId);
    }

    @GetMapping("/members/{memberId}/profiles")
    @Operation(summary = "회원의 프로필 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    ProfileDto getMemberProfile(@PathVariable Long memberId) {
        return profileService.getProfile(memberId);
    }

    @PostMapping("/members/{memberId}/introduction")
    @Operation(summary = "회원 소개글 생성")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    String generateIntroduction(@PathVariable Long memberId) {
        return adminService.generateIntroduction(memberId);
    }

    @PostMapping("/members/{memberId}/introduction/request")
    @Operation(summary = "회원 소개글 생성 요청")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    GenerateIntroductionCommandResponse requestIntroductionGeneration(@PathVariable Long memberId,
                                                                      @RequestBody AdminService.GenerateIntroductionCommand request) {
        return new GenerateIntroductionCommandResponse(adminService.requestIntroductionGeneration(new AdminService.GenerateIntroductionCommand(
                memberId,
                request.systemPrompt(),
                request.userPrompt())
        ));
    }

    public record GenerateIntroductionCommandResponse(Long requestId) {
    }


    @GetMapping("/aiPromptRequests")
    @Operation(summary = "AI 프롬프트 요청 목록 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    PageResponse<AiPromptRequestListViewDto> getRequests(
            @RequestParam(required = false) Long memberId,
            @RequestParam(required = false) RequestStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "requestedAt,desc") String[] sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(parseSort(sort)));

        return aiPromptRequestQueryService.getRequestList(memberId, status, pageable);
    }

    @GetMapping("/aiPromptRequests/{requestId}")
    @Operation(summary = "AI 프롬프트 요청 단건 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    AiPromptRequestDto getRequestDetail(@PathVariable Long requestId) {
        return aiPromptRequestQueryService.getRequestDetail(requestId);
    }

    @GetMapping("/introductions")
    @Operation(summary = "모든 회원 소개글 목록 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    PageResponse<IntroductionListViewDto> getAllIntroductions(@RequestParam(required = false) Long memberId,
                                                              @RequestParam(defaultValue = "0") int page,
                                                              @RequestParam(defaultValue = "20") int size,
                                                              @RequestParam(defaultValue = "createdAt,desc") String[] sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(parseSort(sort)));

        return adminService.getAllIntroductions(memberId, pageable);
    }

    @GetMapping("/introductions/{introductionId}")
    @Operation(summary = "모든 회원 소개글 목록 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    IntroductionDto getIntroduction(@PathVariable Long introductionId) {
        return adminService.getIntroduction(introductionId);
    }


    private Sort.Order[] parseSort(String[] sort) {
        return Arrays.stream(sort)
                .map(s -> {
                    String[] parts = s.split(",");
                    return parts.length > 1 && "desc".equalsIgnoreCase(parts[1])
                            ? Sort.Order.desc(parts[0])
                            : Sort.Order.asc(parts[0]);
                })
                .toArray(Sort.Order[]::new);
    }

}
