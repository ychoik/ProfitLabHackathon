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
    private final SignUpService signUpService;

    public LoginResult loginLocal(LocalLoginCommand command) {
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

    public LoginResult loginApp(AppLoginCommand command) {
        MemberCredential credential = credentialRepository.findByLoginIdAndCredentialType(command.uuid(), CredentialType.APP)
                .orElseGet(() -> {
                    signUpService.signUpApp(new SignUpService.AppSignUpCommand(command.uuid()));
                    return credentialRepository.findByLoginIdAndCredentialType(command.uuid(), CredentialType.APP)
                            .orElseThrow(() -> new BadRequestException("invalid login id"));
                });

        return LoginResult.of(credential.getMember().getId());
    }

    public sealed interface LoginCommand permits LocalLoginCommand, AppLoginCommand {
    }

    public record LocalLoginCommand(String loginId, String password) implements LoginCommand {
    }

    public record AppLoginCommand(String uuid) implements LoginCommand {
    }

    public record LoginResult(String token) {

        public static LoginResult of(Long memberId) {
            String token = String.valueOf(memberId);
            return new LoginResult(token);
        }
    }

}
