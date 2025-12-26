package com.open.backend.baseline.domain.introduction.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "introduction_item")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IntroductionItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "introduction_item_id", nullable = false, updatable = false)
    private Long introductionItemId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "introduction_section_id", nullable = false)
    @Setter(AccessLevel.PACKAGE)
    private IntroductionSection introductionSection;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", nullable = true, length = 1000)
    private String description;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(name = "content", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> content;

    IntroductionItem(CreateIntroductionItemSpec spec) {
        this.name = spec.name();
        this.description = spec.description();
        this.sortOrder = spec.sortOrder();
        this.content = spec.content();
    }

    public void modifyItem(String name, String description, int sortOrder, Map<String, Object> content) {
        this.name = name;
        this.description = description;
        this.sortOrder = sortOrder;
        this.content = content;
    }
}
