package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.common.exception.NotFoundException;
import com.open.backend.baseline.domain.profile.domain.CreateProfileSectionSpec;
import com.open.backend.baseline.domain.profile.domain.Profile;
import com.open.backend.baseline.domain.profile.domain.ProfileDomainService;
import com.open.backend.baseline.domain.profile.domain.ProfileSection;
import com.open.backend.baseline.domain.profile.infra.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProfileSectionService {

    private final ProfileRepository profileRepository;
    private final ProfileDomainService profileDomainService;

    public RegisterSectionResult registerSection(RegisterSectionCommand command) {
        Profile profile = profileRepository.findByMember_Id(command.memberId())
                .orElseThrow(() -> new NotFoundException(String.format("Profile with id %s not found", command.memberId())));

        profileDomainService.addProfileSection(profile, command.specs());
        profileRepository.save(profile);
        return new RegisterSectionResult(profile.getSections().stream()
                .map(ProfileSection::getProfileSectionId).toList());
    }


    public record RegisterSectionCommand(Long memberId, List<CreateProfileSectionSpec> specs) {
    }

    public record RegisterSectionResult(List<Long> sectionIds) {
    }

    /**
     * [수정된 부분] 프로필 섹션을 수정하는 비즈니스 로직을 수행합니다.
     * @param command 섹션 수정에 필요한 데이터
     */
    public void modifySection(ModifySectionCommand command) {
        Profile profile = profileRepository.findByMember_Id(command.memberId())
                .orElseThrow(() -> new NotFoundException("Profile not found for user: " + command.memberId()));

        ProfileSection section = profile.getSections().stream()
                .filter(s -> s.getProfileSectionId().equals(command.sectionId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Section not found with id: " + command.sectionId()));

        section.update(
                command.name(),
                command.description(),
                command.hiddenDescription(),
                command.sortOrder()
        );
    }

    /**
     * [수정된 부분] 프로필 섹션 수정을 위한 Command 객체
     */
    public record ModifySectionCommand(
            Long memberId,
            Long sectionId,
            String name,
            String description,
            String hiddenDescription,
            int sortOrder
    ) {
    }
}
