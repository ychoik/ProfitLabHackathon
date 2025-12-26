package com.open.backend.baseline.domain.profile.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

/**
 * 프로필 항목(경력, 프로젝트, 링크, 기술 등)
 * - 항목 종류마다 사용하는 필드가 다를 수 있으므로 주의
 * - 각 항목마다 어떤 값들이 채워져야하는지 정리 필요
 */
@Entity
@Table(name = "profile_item")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProfileItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "profile_item_id", nullable = false, updatable = false)
    private Long profileItemId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "profile_section_id", nullable = false)
    @Setter(AccessLevel.PACKAGE)
    private ProfileSection profileSection;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", nullable = true, length = 1000)
    private String description;

    @Column(name = "hidden_description", nullable = true, length = 1000)
    private String hiddenDescription;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(name = "content", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> content;

    ProfileItem(CreateProfileItemSpec spec) {
        this.name = spec.name();
        this.description = spec.description();
        this.hiddenDescription = spec.hiddenDescription();
        this.sortOrder = spec.sortOrder();
        this.content = spec.content();
    }

    /**
     * [수정된 부분] 프로필 항목의 정보를 수정합니다.
     * 이 메소드는 컨트롤러에서 요청 DTO의 값들을 받아 엔티티의 상태를 변경하는 역할을 합니다.
     *
     * @param name 항목 이름 (API의 title에 해당)
     * @param hiddenDescription 숨은 설명
     * @param sortOrder 정렬 순서
     * @param content 기타 내용 (JSON 형식)
     */
    public void update(String name, String hiddenDescription, Integer sortOrder, Map<String, Object> content) {
        this.name = name;
        this.hiddenDescription = hiddenDescription;
        this.sortOrder = sortOrder;
        this.content = content;
    }
}
