package com.open.backend.baseline.domain.profile.domain;

import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profile")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Profile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "profile_id", nullable = false, updatable = false)
    private Long profileId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, updatable = false)
    private Member member;

    /**
     * 화면에 표시되는 이름(화면에 표시)
     */
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    /**
     * 공개용 메일
     */
    @Column(name = "public_email", length = 255)
    private String publicEmail;

    @OneToMany(mappedBy = "profile", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, profileSectionId ASC")
    private List<ProfileSection> sections = new ArrayList<>();

    public Profile(CreateProfileSpec spec) {
        this.member = spec.member();
        this.title = spec.title();
        this.publicEmail = spec.publicEmail();
    }

    void addSection(ProfileSection section) {
        sections.add(section);
        section.setProfile(this);
    }

    void removeSection(ProfileSection section) {
        sections.remove(section);
        section.setProfile(null);
    }

    public void modifyProfile(String title, String publicEmail) {
        this.title = title;
        this.publicEmail = publicEmail;
    }
}
