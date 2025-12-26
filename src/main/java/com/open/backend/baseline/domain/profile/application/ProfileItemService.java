package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.domain.profile.domain.*;
import com.open.backend.baseline.domain.profile.infra.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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


    public record RegisterProfileItemCommand(
            Long memberId,
            Long sectionId,
            List<CreateProfileItemSpec> specs
    ) {
    }

    public record RegisterProfileItemResult(List<Long> itemIds) {
    }

}
