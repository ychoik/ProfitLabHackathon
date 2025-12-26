package com.open.backend.baseline.domain.introduction.application;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.open.backend.baseline.domain.introduction.domain.Introduction;
import com.open.backend.baseline.domain.introduction.domain.IntroductionStatus;
import com.open.backend.baseline.domain.introduction.domain.IntroductionVisibility;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public class IntroductionListViewDto {
    private Long introductionId;
    private Long memberId;
    private String title;
    private IntroductionStatus status;
    private IntroductionVisibility visibility;
    private List<String> tags;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Seoul")
    private Instant createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Seoul")
    private Instant updatedAt;

    // FIXME: projection으로 변경
    public static IntroductionListViewDto from(Introduction entity) {
        IntroductionListViewDto dto = new IntroductionListViewDto();
        dto.introductionId = entity.getIntroductionId();
        dto.memberId = entity.getMember().getId();
        dto.title = entity.getTitle();
        dto.status = entity.getStatus();
        dto.visibility = entity.getVisibility();
        dto.tags = entity.getTags();
        dto.createdAt = entity.getCreatedAt();
        dto.updatedAt = entity.getUpdatedAt();
        return dto;
    }
}
