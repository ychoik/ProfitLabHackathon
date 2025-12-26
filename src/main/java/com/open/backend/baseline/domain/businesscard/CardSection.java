//package com.open.backend.baseline.domain.businesscard;
//
//import com.open.backend.baseline.domain.shared.BaseEntity;
//import jakarta.persistence.*;
//import lombok.AccessLevel;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//
//@Entity
//@Table(name = "card_section")
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//public class CardSection extends BaseEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "card_section_id", nullable = false, updatable = false)
//    private Long id;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "business_card_id", nullable = false, updatable = false)
//    private BusinessCard businessCard;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "section_type", nullable = false, length = 30)
//    private CardSectionType sectionType;
//
//    @Column(name = "title", length = 100)
//    private String title;
//
//    @Column(name = "sort_order", nullable = false)
//    private int sortOrder;
//
//    @Column(name = "is_visible", nullable = false)
//    private boolean visible;
//
//}
