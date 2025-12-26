package com.open.backend.baseline.domain.member.api;

import com.open.backend.baseline.domain.member.application.AuthService;
import com.open.backend.baseline.support.docs.ApiBadRequestResponse;
import com.open.backend.baseline.support.docs.ApiConflictResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "회원 인증")
class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "로그인 - id/pw 사용")
    @ApiResponse(responseCode = "200", description = "로그인 성공")
    @ApiBadRequestResponse
    @ApiConflictResponse
    LoginResponse localLogin(@RequestBody @Valid LoginRequest request) {
        var result = authService.loginLocal(new AuthService.LocalLoginCommand(
                request.loginId(), request.password
        ));
        return new LoginResponse(result.token());
    }

    @PostMapping("/login/app")
    @Operation(summary = "[⭕] 모바일 로그인 - uuid 사용(최초 로그인 요청 시 uuid로 회원 생성)")
    @ApiResponse(responseCode = "200", description = "로그인 성공")
    @ApiBadRequestResponse
    @ApiConflictResponse
    LoginResponse appLogin(@RequestBody @Valid AppLoginRequest request) {
        var result = authService.loginApp(new AuthService.AppLoginCommand(
                request.uuid()
        ));
        return new LoginResponse(result.token());
    }

    record AppLoginRequest(@NotEmpty String uuid) {
    }

    record LoginRequest(@NotEmpty String loginId, @NotEmpty String password) {
    }

    record LoginResponse(String token) {
    }

}
