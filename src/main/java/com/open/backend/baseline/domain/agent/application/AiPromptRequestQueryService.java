package com.open.backend.baseline.domain.agent.application;

import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestListViewDto;
import com.open.backend.baseline.domain.agent.infra.AiPromptRequestRepository;
import com.open.backend.baseline.domain.shared.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class AiPromptRequestQueryService {

    private final AiPromptRequestRepository aiPromptRequestRepository;


    public PageResponse<AiPromptRequestListViewDto> getRequestList(Long memberId,
                                                                   RequestStatus status,
                                                                   Pageable pageable) {
        Page<AiPromptRequest> page = aiPromptRequestRepository.searchRequests(memberId, status, pageable);

        List<AiPromptRequestListViewDto> dtos = page.getContent().stream()
                .map(AiPromptRequestListViewDto::from)
                .toList();

        return PageResponse.of(page, dtos);
    }

    public AiPromptRequestDto getRequestDetail(Long requestId) {
        var request = aiPromptRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("AI Prompt Request not found with id: " + requestId));
        return AiPromptRequestDto.from(request);
    }

}
