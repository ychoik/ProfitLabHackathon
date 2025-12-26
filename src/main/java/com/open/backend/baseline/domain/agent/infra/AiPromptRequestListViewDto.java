package com.open.backend.baseline.domain.agent.infra;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.open.backend.baseline.domain.agent.domain.AiPromptRequest;
import com.open.backend.baseline.domain.agent.domain.RequestStatus;
import lombok.Getter;

import java.time.Instant;

@Getter
public class AiPromptRequestListViewDto {
    private Long id;
    private RequestStatus status;
    private Long memberId;
    private String aiProvider;
    private String modelName;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Seoul")
    private Instant requestedAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Seoul")
    private Instant finishedAt;


    public static AiPromptRequestListViewDto from(AiPromptRequest entity) {
        AiPromptRequestListViewDto dto = new AiPromptRequestListViewDto();
        dto.id = entity.getId();
        dto.status = entity.getStatus();
        dto.memberId = entity.getMemberId();
        dto.aiProvider = entity.getAiProvider();
        dto.modelName = entity.getModelName();
        dto.requestedAt = entity.getRequestedAt();
        dto.finishedAt = entity.getFinishedAt();
        return dto;
    }

}
