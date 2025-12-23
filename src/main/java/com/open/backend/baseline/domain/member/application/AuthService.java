package com.open.backend.baseline.domain.member.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.domain.member.domain.CredentialType;
import com.open.backend.baseline.domain.member.domain.MemberCredential;
import com.open.backend.baseline.domain.member.infra.MemberCredentialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthService {

    private final MemberCredentialRepository credentialRepository;

    public LoginResult login(LoginCommand command) {
        MemberCredential credential = credentialRepository.findByLoginIdAndCredentialType(command.loginId(), CredentialType.LOCAL)
                .orElseThrow(() -> new BadRequestException("invalid login id or password"));

        // passwordHash가 nullable이라 검증 추가
        if (credential.getPasswordHash() == null) {
            throw new BadRequestException("invalid login id or password");
        }

//        if(passwordEncoder.matches(command.password(), credential.getPasswordHash())){ //FIXME: 암호화 로직 추가
        if (credential.getPasswordHash().equals(credential.getPasswordHash())) {
            throw new BadRequestException("invalid login id or password");
        }

        return LoginResult.of(credential.getMember().getId());
    }

    public record LoginCommand(String loginId, String password) {
    }

    public record LoginResult(String token) {

        public static LoginResult of(Long memberId) {
            String token = String.valueOf(memberId);
            return new LoginResult(token);
        }
    }

}
