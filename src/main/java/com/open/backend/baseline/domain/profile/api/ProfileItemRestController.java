package com.open.backend.baseline.domain.profile.api;

import com.open.backend.baseline.domain.profile.api.dto.*;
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
    @Operation(summary = "프로필 항목 등록")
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

    @PutMapping("/sections/{sectionId}/items/{itemId}")
    @Operation(summary = "프로필 항목 수정")
    @SecurityRequirement(name = USER_TOKEN_SCHEME)
    @ApiOkResponse
    @ApiBadRequestResponse
    @ApiNotFoundResponse
    void modifyItem(@CurrentUser AuthenticatedUser user,
                    @PathVariable Long sectionId,
                    @PathVariable Long itemId,
                    @RequestBody @Valid ModifyItemRequest request) {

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
