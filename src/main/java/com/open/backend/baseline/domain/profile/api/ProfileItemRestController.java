package com.open.backend.baseline.domain.profile.api;

import com.open.backend.baseline.domain.profile.api.dto.ItemListResponse;
import com.open.backend.baseline.domain.profile.api.dto.ItemDetailResponse;
import com.open.backend.baseline.domain.profile.api.dto.RegisterItemRequest;
import com.open.backend.baseline.domain.profile.api.dto.RegisterItemResponse;
import com.open.backend.baseline.domain.profile.api.dto.ModifyItemRequest;
import com.open.backend.baseline.domain.profile.application.ProfileItemService;
import com.open.backend.baseline.domain.profile.domain.CreateProfileItemSpec;
import com.open.backend.baseline.support.docs.ApiBadRequestResponse;
import com.open.backend.baseline.support.docs.ApiNotFoundResponse;
import com.open.backend.baseline.support.docs.ApiOkResponse;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
// import jakarta.transaction.Transactional; // [수정된 부분] @Transactional은 서비스 계층으로 이동했으므로 삭제
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
@Tag(name = "Profile Item", description = "프로필 항목")
class ProfileItemRestController {

    private final ProfileItemService profileItemService;
    // [수정된 부분] ProfileRepository는 서비스 계층으로 이동했으므로 컨트롤러에서는 삭제합니다.
    // private final ProfileRepository profileRepository;


    @GetMapping("/sections/{sectionId}/items")
    @Operation(summary = "프로필 항목 목록 조회")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiNotFoundResponse
    ItemListResponse listItems(@CurrentUser AuthenticatedUser user,
                               @PathVariable Long sectionId) {
        return new ItemListResponse(List.of(
                new ItemListResponse.ItemInfo(1L, sectionId, "PostgreSQL", "이걸로 벡터 검색도 해봤어요",
                        Map.of("proficiency", "advanced", "yearsOfExperience", 2,
                                "tags", List.of("database", "backend")), 1),
                new ItemListResponse.ItemInfo(2L, sectionId, "Spring Boot", "주력 백엔드 프레임워크",
                        Map.of("proficiency", "expert", "yearsOfExperience", 3,
                                "tags", List.of("backend", "java")), 2)
        ));
    }

    @GetMapping("/sections/{sectionId}/items/{itemId}")
    @Operation(summary = "프로필 항목 단건 조회")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiNotFoundResponse
    ItemDetailResponse getItemDetail(@CurrentUser AuthenticatedUser user,
                                     @PathVariable Long sectionId,
                                     @PathVariable Long itemId) {
        return new ItemDetailResponse(itemId, sectionId, "PostgreSQL",
                "이걸로 벡터 검색도 해봤어요",
                Map.of("proficiency", "advanced", "yearsOfExperience", 2,
                        "tags", List.of("database", "backend")), 1);
    }

    @PostMapping("/sections/{sectionId}/items")
    @Operation(summary = "[⭕}프로필 항목 등록")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiResponse(responseCode = "200", description = "프로필 항목 등록 성공")
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    RegisterItemResponse registerItem(@CurrentUser AuthenticatedUser user,
                                      @PathVariable Long sectionId,
                                      @RequestBody @Valid RegisterItemRequest request) {
        Long itemId = profileItemService.registerProfileItem(new ProfileItemService.RegisterProfileItemCommand(
                user.getUserId(),
                sectionId,
                List.of(new CreateProfileItemSpec(
                        request.name(),
                        request.description(),
                        request.hiddenDescription(),
                        request.sortOrder(),
                        request.content()
                ))
        )).itemIds().getFirst();
        return new RegisterItemResponse(itemId);
    }

    /**
     * [수정된 부분] 프로필 항목을 수정합니다.
     * 실제 로직은 서비스 계층으로 위임하고, 컨트롤러는 요청을 전달하는 역할만 수행합니다.
     */
    // @Transactional // [수정된 부분] @Transactional은 서비스 계층으로 이동했으므로 컨트롤러에서는 삭제합니다.
    @PutMapping("/sections/{sectionId}/items/{itemId}")
    @Operation(summary = "[⭕]프로필 항목 수정")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    void modifyItem(@CurrentUser AuthenticatedUser user,
                    @PathVariable Long sectionId,
                    @PathVariable Long itemId,
                    @RequestBody @Valid ModifyItemRequest request) {

        // [수정된 부분] 모든 비즈니스 로직을 Service Layer로 위임합니다.
        // 컨트롤러는 요청 데이터를 Command 객체로 만들어 서비스를 호출하는 역할만 담당합니다.
        var command = new ProfileItemService.ModifyProfileItemCommand(
                user.getUserId(), // 현재 인증된 사용자 ID
                sectionId, // URL 경로 변수로부터 섹션 ID
                itemId, // URL 경로 변수로부터 아이템 ID
                request.title(), // 요청 본문(request body)으로부터 새로운 항목 이름
                request.hiddenDescription(), // 요청 본문(request body)으로부터 새로운 숨은 설명
                request.sortOrder(), // 요청 본문(request body)으로부터 새로운 정렬 순서
                (Map<String, Object>) request.content() // 요청 본문(request body)으로부터 새로운 기타 내용
        );
        profileItemService.modifyProfileItem(command); // 서비스 메소드 호출
    }

    @DeleteMapping("/sections/{sectionId}/items/{itemId}")
    @Operation(summary = "프로필 항목 삭제")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiNotFoundResponse
    void deleteItem(@CurrentUser AuthenticatedUser user,
                    @PathVariable Long sectionId,
                    @PathVariable Long itemId) {

    }

}
