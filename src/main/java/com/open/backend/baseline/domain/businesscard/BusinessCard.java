//package com.open.backend.baseline.domain.businesscard;
//
//import com.open.backend.baseline.domain.member.domain.Member;
//import com.open.backend.baseline.domain.shared.BaseEntity;
//import jakarta.persistence.*;
//import lombok.AccessLevel;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//
//import java.time.Instant;
//
//@Entity
//@Table(name = "business_card")
//@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
//public class BusinessCard extends BaseEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "business_card_id", nullable = false, updatable = false)
//    private Long businessCardId;
//
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "member_id", nullable = false, updatable = false)
//    private Member member;
//
//    @Column(name = "title", nullable = false, length = 80)
//    private String title;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "visibility", nullable = false, length = 20)
//    private CardVisibility visibility;
//
//    /**
//     * 명함 접근 토큰(링크)
//     * - 불규칙한 문자열로 생성
//     */
//    @Column(name = "share_token", length = 80, unique = true)
//    private String shareToken;
//
//    @Column(name = "published_at")
//    private Instant publishedAt;
//
//}
