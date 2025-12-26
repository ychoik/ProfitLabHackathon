package com.open.backend.baseline.domain.introduction.domain;

import com.open.backend.baseline.domain.member.domain.Member;
import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "introduction")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Introduction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "introduction_id", nullable = false, updatable = false)
    private Long introductionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, updatable = false)
    private Member member;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "qr_code", columnDefinition = "TEXT")
    private String qrCode;

    @Column(name = "visibility", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private IntroductionVisibility visibility;

    @Column(name = "status", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private IntroductionStatus status;

    @Column(name = "tags", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> tags;

    @OneToMany(mappedBy = "introduction", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, introductionSectionId ASC")
    private List<IntroductionSection> sections = new ArrayList<>();

    public Introduction(CreateIntroductionSpec spec) {
        this.member = spec.member();
//        this.title = spec.title();
//        this.content = spec.content();
        this.visibility = IntroductionVisibility.PUBLIC;
        this.status = IntroductionStatus.DRAFT;
//        this.tags = spec.tags() != null ? new ArrayList<>(spec.tags()) : new ArrayList<>();
    }

    void addSection(IntroductionSection section) {
        sections.add(section);
        section.setIntroduction(this);
    }

    void removeSection(IntroductionSection section) {
        sections.remove(section);
        section.setIntroduction(null);
    }

    public void modifyIntroduction(String title, String content, IntroductionVisibility visibility, IntroductionStatus status, List<String> tags) {
        this.title = title;
        this.content = content;
        this.visibility = visibility;
        this.status = status;
        this.tags = tags != null ? new ArrayList<>(tags) : new ArrayList<>();
    }

    public void publish() {
        this.status = IntroductionStatus.PUBLISHED;
    }

    public void draft() {
        this.status = IntroductionStatus.DRAFT;
    }

    public void changeVisibility(IntroductionVisibility visibility) {
        this.visibility = visibility;
    }

    public void publishWithQrCode(String qrCode) {
        this.status = IntroductionStatus.PUBLISHED;
        this.qrCode = qrCode;
    }

}
