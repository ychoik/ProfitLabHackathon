package com.open.backend.baseline.domain.introduction.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "introduction_section")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IntroductionSection extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "introduction_section_id", nullable = false, updatable = false)
    private Long introductionSectionId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "introduction_id", nullable = false, updatable = false)
    @Setter(AccessLevel.PACKAGE)
    private Introduction introduction;

    @Column(name = "section_type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private IntroductionSectionType sectionType;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", nullable = true, length = 1000)
    private String description;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @OneToMany(mappedBy = "introductionSection", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC, introductionItemId ASC")
    private List<IntroductionItem> items = new ArrayList<>();

    IntroductionSection(CreateIntroductionSectionSpec spec) {
        this.sectionType = spec.sectionType();
        this.name = spec.name();
        this.description = spec.description();
        this.sortOrder = spec.sortOrder();
    }

    void addItem(IntroductionItem item) {
        items.add(item);
        item.setIntroductionSection(this);
    }

    void removeItem(IntroductionItem item) {
        items.remove(item);
        item.setIntroductionSection(null);
    }

    public void modifySection(String name, String description, int sortOrder) {
        this.name = name;
        this.description = description;
        this.sortOrder = sortOrder;
    }
}
