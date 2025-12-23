package com.open.backend.baseline.domain.member.infra;

import com.open.backend.baseline.domain.member.domain.CredentialType;
import com.open.backend.baseline.domain.member.domain.MemberCredential;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberCredentialRepository extends JpaRepository<MemberCredential, Long> {

    Optional<MemberCredential> findByLoginIdAndCredentialType(String loginId, CredentialType credentialType);

    boolean existsByCredentialTypeAndLoginId(CredentialType credentialType, String loginId);

}
