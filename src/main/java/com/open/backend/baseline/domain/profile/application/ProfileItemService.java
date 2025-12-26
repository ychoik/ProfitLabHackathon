package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.common.exception.NotFoundException; // [수정된 부분] NotFoundException 사용을 위한 import 추가
import com.open.backend.baseline.domain.profile.domain.*;
import com.open.backend.baseline.domain.profile.infra.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map; // [수정된 부분] Map 사용을 위한 import 추가

@Service
@Transactional
@RequiredArgsConstructor
public class ProfileItemService {

    private final ProfileRepository profileRepository;
    private final ProfileDomainService profileDomainService;


    public RegisterProfileItemResult registerProfileItem(RegisterProfileItemCommand command) {
        Profile profile = profileRepository.findByMember_Id(command.memberId())
                .orElseThrow(() -> new BadRequestException("Profile not found with id: " + command.memberId()));

        ProfileSection section = profile.getSections().stream()
                .filter(s -> s.getProfileSectionId().equals(command.sectionId()))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Profile section not found with id: " + command.sectionId()));

        profileDomainService.addProfileItem(section, command.specs());
        profileRepository.save(profile);
        List<Long> itemIds = section.getItems().stream()
                .skip(section.getItems().size() - command.specs().size())
                .map(ProfileItem::getProfileItemId)
                .toList();
        return new RegisterProfileItemResult(itemIds);
    }

    /**
     * [수정된 부분] 프로필 항목 수정 로직을 서비스 계층으로 이동시켰습니다.
     * 컨트롤러로부터 Command 객체를 받아 비즈니스 로직을 수행합니다.
     * 1. 사용자 ID로 프로필(Aggregate Root)을 조회합니다.
     * 2. 프로필 내에서 요청된 sectionId에 해당하는 섹션을 찾습니다.
     * 3. 섹션 내에서 요청된 itemId에 해당하는 항목을 찾습니다.
     * 4. 찾은 항목(Entity)의 update 메소드를 호출하여 상태를 변경합니다.
     * 서비스 클래스에 @Transactional이 적용되어 있으므로, 메소드가 종료될 때 변경된 내용이 자동으로 DB에 반영됩니다.
     */
    public void modifyProfileItem(ModifyProfileItemCommand command) {
        // [수정된 부분] 사용자 ID로 프로필(Aggregate Root)을 조회합니다.
        Profile profile = profileRepository.findByMember_Id(command.memberId())
                .orElseThrow(() -> new NotFoundException("Profile not found for user: " + command.memberId()));

        // [수정된 부분] 프로필 내에서 요청된 sectionId에 해당하는 섹션을 찾습니다.
        ProfileSection section = profile.getSections().stream()
                .filter(s -> s.getProfileSectionId().equals(command.sectionId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Section not found with id: " + command.sectionId()));

        // [수정된 부분] 섹션 내에서 요청된 itemId에 해당하는 항목을 찾습니다.
        ProfileItem item = section.getItems().stream()
                .filter(i -> i.getProfileItemId().equals(command.itemId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Item not found with id: " + command.itemId()));

        // [수정된 부분] 찾은 항목(Entity)의 update 메소드를 호출하여 상태를 변경합니다.
        item.update(
                command.name(),
                command.hiddenDescription(),
                command.sortOrder(),
                command.content()
        );
        // 서비스 클래스에 @Transactional이 적용되어 있으므로, 메소드가 종료될 때 변경된 내용이 자동으로 DB에 반영됩니다.
    }

    // --- Inner Records for Commands/Results ---

    public record RegisterProfileItemCommand(
            Long memberId,
            Long sectionId,
            List<CreateProfileItemSpec> specs
    ) {
    }

    public record RegisterProfileItemResult(List<Long> itemIds) {
    }

    /**
     * [수정된 부분] 프로필 항목 수정을 위한 Command 객체 정의
     * 컨트롤러로부터 서비스로 전달되는 데이터 묶음입니다.
     */
    public record ModifyProfileItemCommand(
            Long memberId, // 수정 요청을 한 사용자의 ID
            Long sectionId, // 수정할 항목이 속한 섹션의 ID
            Long itemId, // 수정할 항목의 ID
            String name, // 새 항목 이름 (API의 title에 해당)
            String hiddenDescription, // 새 숨은 설명
            Integer sortOrder, // 새 정렬 순서
            Map<String, Object> content // 새 기타 내용 (JSON 형식)
    ) {
    }
}
