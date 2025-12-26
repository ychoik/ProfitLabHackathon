package com.open.backend.baseline.domain.agent.infra;

import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AiPromptRequestCustomRepository {

    Page<AiPromptRequest> searchRequests(Long memberId, RequestStatus status, Pageable pageable);

}
