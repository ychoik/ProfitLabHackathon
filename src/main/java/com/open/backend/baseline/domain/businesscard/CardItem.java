//package com.open.backend.baseline.domain.businesscard;
//
//import com.open.backend.baseline.domain.shared.BaseEntity;
//import jakarta.persistence.*;
//import lombok.AccessLevel;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.JdbcTypeCode;
//import org.hibernate.type.SqlTypes;
//
//import java.util.Map;
//
//@Entity
//@Table(name = "card_item")
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//public class CardItem extends BaseEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "card_item_id", nullable = false, updatable = false)
//    private Long cardItemId;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "card_section_id", nullable = false, updatable = false)
//    private CardSection cardSection;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "item_type", nullable = false, length = 30)
//    private CardItemType itemType;
//
//    @Column(name = "source_profile_item_id")
//    private Long sourceProfileItemId;
//
//    /**
//     * 화면 표시용 제목(예: 링크 라벨, 항목 타이틀)
//     */
//    @Column(name = "display_title", length = 200)
//    private String displayTitle;
//
//    @Column(name = "display_text", length = 1000)
//    private String displayText;
//
//    @Column(name = "url", length = 2048)
//    private String url;
//
//    @Column(name = "sort_order", nullable = false)
//    private int sortOrder;
//
//    @Column(name = "attributes", columnDefinition = "jsonb")
//    @JdbcTypeCode(SqlTypes.JSON)
//    private Map<String, Object> attributes;
//
//}
