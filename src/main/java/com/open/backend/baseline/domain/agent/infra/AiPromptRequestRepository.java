package com.open.backend.baseline.domain.agent.infra;

import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AiPromptRequestRepository extends JpaRepository<AiPromptRequest, Long>, AiPromptRequestCustomRepository {

    @Query(
            value = """
                      WITH next AS (
                        SELECT id
                        FROM ai_prompt_request
                        WHERE status = 'PENDING'
                        ORDER BY requested_at
                        FOR UPDATE SKIP LOCKED
                        LIMIT 1
                      )
                      UPDATE ai_prompt_request
                      SET status = 'RUNNING',
                          started_at = now()
                      WHERE id IN (SELECT id FROM next)
                      RETURNING id
                    """,
            nativeQuery = true
    )
    Long pickNextIdAndMarkRunning();

}
