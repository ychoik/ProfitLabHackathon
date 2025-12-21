package com.open.backend.baseline.domain.member.infra;

import com.open.backend.baseline.domain.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
