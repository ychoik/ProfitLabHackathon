package com.open.backend.baseline.domain.profile.api;

import com.open.backend.baseline.domain.profile.application.ProfileDto;
import com.open.backend.baseline.domain.profile.application.ProfileService;
import com.open.backend.baseline.support.docs.ApiNotFoundResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
@Tag(name = "Profile", description = "프로필")
class ProfileRestController {

    private final ProfileService profileService;


    @GetMapping("/me")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @Operation(summary = "[⭕] 내 프로필 조회 - 하위 섹션, 항목 포함")
    @ApiOkResponse
    ProfileDto getMyProfile(@CurrentUser AuthenticatedUser user) {
        return profileService.getProfile(user.getUserId());
    }

    @PutMapping("/me")
    @Operation(summary = "[⭕] 내 프로필 수정 - 프로필의 기본 정보 수정")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiNotFoundResponse
    void modifyMyProfile(@CurrentUser AuthenticatedUser user,
                         @RequestBody @Valid ModifyMyProfileRequest request) {
        profileService.modifyProfile(new ProfileService.ModifyProfileCommand(
                user.getUserId(), request.title(), request.publicEmail()
        ));
    }

    public record ModifyMyProfileRequest(
            @NotEmpty String title, String publicEmail
    ) {
    }

}
