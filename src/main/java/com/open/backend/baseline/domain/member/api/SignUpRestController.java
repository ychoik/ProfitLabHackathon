package com.open.backend.baseline.domain.member.api;

import com.open.backend.baseline.domain.member.application.SignUpService;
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
@RequestMapping("/api/v1/signUp")
@RequiredArgsConstructor
@Tag(name = "SignUp", description = "회원가입")
class SignUpRestController {

    private final SignUpService signUpService;


    @PostMapping
    @Operation(summary = "회원가입")
    @ApiResponse(responseCode = "200", description = "회원가입 성공")
    @ApiBadRequestResponse
    @ApiConflictResponse
    void signUp(@RequestBody @Valid SignUpRequest request) {
        signUpService.signUp(new SignUpService.LocalSignUpCommand(
                request.loginId(), request.password(), request.name()
        ));
    }

    record SignUpRequest(@NotEmpty String loginId, @NotEmpty String password, @NotEmpty String name) {
    }

}
