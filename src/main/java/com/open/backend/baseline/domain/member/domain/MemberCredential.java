package com.open.backend.baseline.domain.member.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "member_credential")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class MemberCredential extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "credential_type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private CredentialType credentialType;

    @Column(name = "login_id", length = 100)
    private String loginId;

    @Column(name = "password_hash", length = 255)
    private String passwordHash;

    public static MemberCredential local(Member member, String loginId, String passwordHash) {
        MemberCredential memberCredential = new MemberCredential();
        memberCredential.member = member;
        memberCredential.credentialType = CredentialType.LOCAL;
        memberCredential.loginId = loginId;
        memberCredential.passwordHash = passwordHash;
        return memberCredential;
    }

    public static MemberCredential app(Member member, String uuid) {
        MemberCredential memberCredential = new MemberCredential();
        memberCredential.member = member;
        memberCredential.credentialType = CredentialType.APP;
        memberCredential.loginId = uuid;
        memberCredential.passwordHash = null;
        return memberCredential;
    }

}
