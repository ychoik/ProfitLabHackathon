package com.open.backend.baseline.domain.agent.infra;

import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.open.backend.baseline.domain.agent.domain.QAiPromptRequest.aiPromptRequest;

@Repository
@Transactional
@RequiredArgsConstructor
public class AiPromptRequestRepositoryImpl implements AiPromptRequestCustomRepository {

    private final JPAQueryFactory factory;

    @Override
    public Page<AiPromptRequest> searchRequests(Long memberId, RequestStatus status, Pageable pageable) {

        // 데이터 조회 쿼리
        List<AiPromptRequest> content = factory.selectFrom(aiPromptRequest)
                .where(
                        memberIdEq(memberId),
                        statusEq(status)
                )
                .orderBy(aiPromptRequest.requestedAt.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        // 카운트 쿼리 (최적화)
        JPAQuery<Long> countQuery = factory
                .select(aiPromptRequest.count())
                .from(aiPromptRequest)
                .where(
                        memberIdEq(memberId),
                        statusEq(status)
                );

        return PageableExecutionUtils.getPage(content, pageable, countQuery::fetchOne);
    }

    private BooleanExpression statusEq(RequestStatus status) {
        return status != null ? aiPromptRequest.status.eq(status) : null;
    }

    private BooleanExpression memberIdEq(Long memberId) {
        return memberId != null ? aiPromptRequest.memberId.eq(memberId) : null;
    }

}
