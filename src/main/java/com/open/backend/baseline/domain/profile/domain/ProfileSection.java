package com.open.backend.baseline.domain.profile.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "profile_section")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProfileSection extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "profile_section_id", nullable = false, updatable = false)
    private Long profileSectionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "profile_id", nullable = false, updatable = false)
    @Setter(AccessLevel.PACKAGE)
    private Profile profile;

    @Column(name = "section_type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private ProfileSectionType sectionType;

    /**
     * 화면에 표시되는 이름
     */
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", nullable = true, length = 1000)
    private String description;

    @Column(name = "hidden_description", nullable = true, length = 1000)
    private String hiddenDescription;

    /**
     * 섹션 표시 순서(작을수록 먼저)
     */
    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @OneToMany(mappedBy = "profileSection", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, profileItemId ASC")
    private List<ProfileItem> items = new ArrayList<>();

    ProfileSection(CreateProfileSectionSpec spec) {
        this.sectionType = spec.sectionType();
        this.name = spec.name();
        this.description = spec.description();
        this.hiddenDescription = spec.hiddenDescription();
        this.sortOrder = spec.sortOrder();
    }

    void addItem(ProfileItem item) {
        items.add(item);
        item.setProfileSection(this);
    }

    /**
     * [수정된 부분] 프로필 섹션의 정보를 수정합니다.
     * @param name 섹션 이름
     * @param description 섹션 설명
     * @param hiddenDescription 숨은 설명
     * @param sortOrder 정렬 순서
     */
    public void update(String name, String description, String hiddenDescription, int sortOrder) {
        this.name = name;
        this.description = description;
        this.hiddenDescription = hiddenDescription;
        this.sortOrder = sortOrder;
    }
}
