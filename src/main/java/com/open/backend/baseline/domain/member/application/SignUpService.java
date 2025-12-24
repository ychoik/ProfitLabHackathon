package com.open.backend.baseline.domain.member.application;

import com.open.backend.baseline.common.exception.BadRequestException;
import com.open.backend.baseline.common.exception.ConflictException;
import com.open.backend.baseline.domain.member.domain.CredentialType;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.domain.MemberCredential;
import com.open.backend.baseline.domain.member.infra.MemberCredentialRepository;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class SignUpService {

    private final MemberRepository memberRepository;
    private final MemberCredentialRepository credentialRepository;

    @Transactional
    public void signUp(SignUpCommand command) {
        if (credentialRepository.existsByCredentialTypeAndLoginId(CredentialType.LOCAL, command.loginId())) {
            throw new BadRequestException("already existing login id");
        }

        Member member = new Member(command.name());
        MemberCredential credential = MemberCredential.local(member, command.loginId(), command.password());
        member.addCredential(credential);

        try {
            memberRepository.save(member);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("conflict during sign up");
        }
    }

    public record SignUpCommand(String loginId, String password, String name) {
    }

}
