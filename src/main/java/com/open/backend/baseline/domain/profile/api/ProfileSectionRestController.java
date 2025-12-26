package com.open.backend.baseline.domain.profile.api;

import com.open.backend.baseline.domain.profile.api.dto.ModifySectionRequest;
import com.open.backend.baseline.domain.profile.api.dto.RegisterSectionRequest;
import com.open.backend.baseline.domain.profile.api.dto.RegisterSectionResponse;
import com.open.backend.baseline.domain.profile.api.dto.SectionListResponse;
import com.open.backend.baseline.domain.profile.application.ProfileSectionService;
import com.open.backend.baseline.domain.profile.domain.CreateProfileSectionSpec;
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

import java.util.List;

import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@RestController
@RequestMapping("/api/v1/profiles/sections")
@RequiredArgsConstructor
@Tag(name = "Profile Section", description = "프로필 섹션")
class ProfileSectionRestController {

    private final ProfileSectionService profileSectionService;


    @GetMapping
    @Operation(summary = "프로필 섹션 목록 조회")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    SectionListResponse listSections(@CurrentUser AuthenticatedUser user) {
        return new SectionListResponse(List.of(
                new SectionListResponse.SectionInfo(1L, "basicInfo", "기본 정보", "이름, 연락처, 소개 등",
                        "사용자 기본 정보 섹션", 1, 5),
                new SectionListResponse.SectionInfo(2L, "techStack", "기술 스택", "보유 기술 및 도구",
                        "내가 사용할 수 있는 기술들", 2, 8)
        ));
    }

    @PostMapping
    @Operation(summary = "[⭕]프로필 섹션 등록")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiResponse(responseCode = "200", description = "프로필 섹션 등록 성공")
    @ApiBadRequestResponse
    RegisterSectionResponse createSection(@CurrentUser AuthenticatedUser user,
                                          @RequestBody @Valid RegisterSectionRequest request) {
        Long sectionId = profileSectionService.registerSection(new ProfileSectionService.RegisterSectionCommand(
                user.getUserId(),
                List.of(
                        new CreateProfileSectionSpec(
                                request.sectionType(),
                                request.name(),
                                request.description(),
                                request.hiddenDescription(),
                                request.sortOrder()
                        )
                )
        )).sectionIds().getFirst();
        return new RegisterSectionResponse(sectionId);
    }

    @PutMapping("/{sectionId}")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @Operation(summary = "[⭕]프로필 섹션 수정")
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    void modifySection(@CurrentUser AuthenticatedUser user,
                       @PathVariable Long sectionId,
                       @RequestBody @Valid ModifySectionRequest request) {
        // [수정된 부분] 요청 데이터를 Command 객체로 만들어 서비스 계층에 전달합니다.
        var command = new ProfileSectionService.ModifySectionCommand(
                user.getUserId(),
                sectionId,
                request.name(),
                request.description(),
                request.hiddenDescription(),
                request.sortOrder()
        );
        profileSectionService.modifySection(command);
    }

    @DeleteMapping("/{sectionId}")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @Operation(summary = "프로필 섹션 삭제")
    @ApiOkResponse
    @ApiNotFoundResponse
    void deleteSection(@CurrentUser AuthenticatedUser user,
                       @PathVariable Long sectionId) {

    }

}
