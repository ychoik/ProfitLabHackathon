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

}
