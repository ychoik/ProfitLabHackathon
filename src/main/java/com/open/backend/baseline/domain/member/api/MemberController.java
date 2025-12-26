package com.open.backend.baseline.domain.member.api;

import com.open.backend.baseline.domain.member.application.MemberService;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.support.docs.*;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@RestController
@RequestMapping("/api/v1/members")
@RequiredArgsConstructor
@Tag(name = "Member", description = "회원 관리")
class MemberController {

    private final MemberService memberService;

    @PostMapping
    @Operation(summary = "회원 등록")
    @ApiResponse(responseCode = "200", description = "회원 등록 성공")
    @ApiBadRequestResponse
    @ApiConflictResponse
    CreateMemberResponse createMember(@RequestBody @Valid CreateMemberRequest request) {
        Member member = memberService.createMember(request.name());
        return new CreateMemberResponse(member.getId());
    }

    @GetMapping("/me")
    @Operation(summary = "[⭕] 내 정보 조회")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    MemberResponse me(@CurrentUser AuthenticatedUser user) {
        Member member = memberService.findMember(user.getUserId());
        return new MemberResponse(member.getId(), member.getName());
    }

    @GetMapping("/{memberId}")
    @Operation(summary = "회원 정보 조회")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    MemberResponse findMember(@PathVariable Long memberId) {
        Member member = memberService.findMember(memberId);
        return new MemberResponse(member.getId(), member.getName());
    }

    @PutMapping("/me")
    @Operation(summary = "내 정보 수정")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    void modifyMemberName(@CurrentUser AuthenticatedUser user,
                          @RequestBody @Valid MemberController.ModifyMemberRequest request) {
        memberService.modifyMemberName(user.getUserId(), request.name());
    }

    @DeleteMapping("/me")
    @Operation(summary = "회원 탈퇴")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiUnauthorizedResponse
    @ApiForbiddenResponse
    @ApiNotFoundResponse
    void deleteMember(@CurrentUser(roles = {"ADMIN"}) AuthenticatedUser user) {
        memberService.deleteMember(user.getUserId());
    }

    @DeleteMapping("/{memberId}")
    @Operation(summary = "회원 강퇴")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiUnauthorizedResponse
    @ApiForbiddenResponse
    @ApiNotFoundResponse
    void deleteMember(@CurrentUser AuthenticatedUser user,
                      @PathVariable Long memberId) {
        memberService.deleteMember(memberId);
    }

    record CreateMemberRequest(@NotNull String name) {
    }

    record CreateMemberResponse(Long id) {
    }

    record ModifyMemberRequest(@NotNull String name) {
    }

    record MemberResponse(Long id, String name) {
    }

}
