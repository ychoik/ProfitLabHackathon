package com.open.backend.baseline.domain.member.application;

import com.open.backend.baseline.common.exception.UnauthorizedException;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.UserAuthenticator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class MemberAuthenticator implements UserAuthenticator {

    private final MemberRepository memberRepository;

    @Override
    public AuthenticatedUser authenticate(String token) {
        Long userId;
        try {
            userId = extractUserIdFromToken(token);
        } catch (NumberFormatException e) {
            throw new UnauthorizedException("Invalid token");
        }
        Member member = memberRepository.findById(userId)
                .orElseThrow(() -> new UnauthorizedException("User not found"));

        return new AuthenticatedUser(token, member.getId(), Set.of("USER")); //FIXME: 사용자 권한 처리
    }

    private Long extractUserIdFromToken(String token) {
        return Long.valueOf(token);
    }

}
