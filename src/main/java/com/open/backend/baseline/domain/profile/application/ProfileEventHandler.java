package com.open.backend.baseline.domain.profile.application;

import com.open.backend.baseline.domain.member.application.CompleteSignUpEvent;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProfileEventHandler {

    private final MemberRepository memberRepository;

    private final ProfileService profileService;


    @EventListener
    public void handleCompleteSignUpEvent(CompleteSignUpEvent event) {
        profileService.registerProfile(new ProfileService.RegisterProfileCommand(
                event.memberId(), "New Profile", null
        ));
    }

}
