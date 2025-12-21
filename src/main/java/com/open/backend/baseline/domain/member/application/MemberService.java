package com.open.backend.baseline.domain.member.application;

import com.open.backend.baseline.common.exception.NotFoundException;
import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.member.infra.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class MemberService {

    private final MemberRepository memberRepository;

    public Member createMember(@NonNull String name) {
        log.info("Creating member with name: {}", name);
        return memberRepository.save(new Member(name));
    }

    @Transactional(readOnly = true)
    public Member findMember(@NonNull Long memberId) {
        log.info("Finding member with ID: {}", memberId);
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new NotFoundException("Member not found"));
    }

    public void modifyMemberName(@NonNull Long memberId, @NonNull String newName) {
        log.info("Updating member with ID: {}", memberId);
        Member member = findMember(memberId);
        member.modifyName(newName);
    }

    public void deleteMember(@NonNull Long memberId) {
        log.info("Deleting member with ID: {}", memberId);
        memberRepository.deleteById(memberId);
    }

}
