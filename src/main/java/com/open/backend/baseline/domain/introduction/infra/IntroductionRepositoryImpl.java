package com.open.backend.baseline.domain.introduction.infra;

import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.open.backend.baseline.domain.introduction.domain.QIntroduction.introduction;

@Repository
@RequiredArgsConstructor
public class IntroductionRepositoryImpl implements IntroductionCustomRepository {

    private final JPAQueryFactory factory;

    @Override
    public Page<Introduction> searchIntroductions(Long memberId, Pageable pageable) {

        // 데이터 조회 쿼리
        List<Introduction> content = factory.selectFrom(introduction)
                .where(
                        memberIdEq(memberId)
                )
                .orderBy(introduction.createdAt.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        // 카운트 쿼리 (최적화)
        JPAQuery<Long> countQuery = factory
                .select(introduction.count())
                .from(introduction)
                .where(
                        memberIdEq(memberId)
                );

        return PageableExecutionUtils.getPage(content, pageable, countQuery::fetchOne);
    }


    private BooleanExpression memberIdEq(Long memberId) {
        return memberId != null ? introduction.member.id.eq(memberId) : null;
    }


}
