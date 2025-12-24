package com.open.backend.baseline.domain.profile.api;

import com.open.backend.baseline.domain.profile.api.dto.MyProfileResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
@Tag(name = "Profile", description = "프로필")
class ProfileRestController {

    @GetMapping("/me")
    @Operation(summary = "내 프로필 조회")
    @ApiOkResponse
    MyProfileResponse getMyProfile() {
        return new MyProfileResponse(1L, List.of(
                new MyProfileResponse.MySectionInfo(1L, "기본 정보", "이름, 연락처, 소개 등",
                        "사용자 기본 정보 섹션", 1,
                        List.of(new MyProfileResponse.MyItemInfo(1L, 1L, "김개발", "백엔드 개발자",
                                Map.of("email", "dev@example.com", "phone", "010-1234-5678"), 1))),
                new MyProfileResponse.MySectionInfo(2L, "기술 스택", "보유 기술 및 도구",
                        "내가 사용할 수 있는 기술들", 2,
                        List.of(new MyProfileResponse.MyItemInfo(2L, 2L, "Spring Boot", "주력 프레임워크",
                                Map.of("proficiency", "expert", "yearsOfExperience", 3), 1)))
        ));
    }

}
