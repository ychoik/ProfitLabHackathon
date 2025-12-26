package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import com.open.backend.baseline.domain.profile.domain.CreateProfileSpec;
import com.open.backend.baseline.domain.profile.domain.Profile;
import com.open.backend.baseline.domain.profile.infra.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProfileService {

    private final MemberRepository memberRepository;
    private final ProfileRepository profileRepository;

    public ProfileDto getProfile(Long memberId) {
        Profile profile = profileRepository.findByMember_Id(memberId)
                .orElseThrow(() -> new BadRequestException("Profile not found for member id: " + memberId));
        return ProfileDto.from(profile);
    }


    public RegisterProfileResult registerProfile(RegisterProfileCommand command) {
        Member member = memberRepository.findById(command.memberId())
                .orElseThrow(() -> new BadRequestException("Member not found with id: " + command.memberId()));

        Profile profile = new Profile(
                new CreateProfileSpec(member, command.title(), command.publicEmail())
        );
        Profile savedProfile = profileRepository.save(profile);
        return new RegisterProfileResult(savedProfile.getProfileId());
    }

    public void modifyProfile(ModifyProfileCommand command) {
        Profile profile = profileRepository.findByMember_Id(command.memberId())
                .orElseThrow(() -> new BadRequestException("Profile not found for member id: " + command.memberId()));
        profile.modifyProfile(command.title(), command.publicEmail());
    }

    public record RegisterProfileCommand(Long memberId, String title, String publicEmail) {
    }

    public record RegisterProfileResult(Long profileId) {
    }

    public record ModifyProfileCommand(Long memberId, String title, String publicEmail) {
    }

}
