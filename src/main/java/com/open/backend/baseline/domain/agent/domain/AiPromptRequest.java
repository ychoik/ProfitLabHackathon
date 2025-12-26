package com.open.backend.baseline.domain.agent.domain;

import com.open.backend.baseline.domain.shared.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.util.Assert;

import java.time.Instant;
import java.util.Map;

@Entity
@Table(name = "ai_prompt_request")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class AiPromptRequest extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "status", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "introduction_id") //FIXME
    private Long introductionId;

    @Column(name = "profile_snapshot", nullable = false, columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> profileSnapshot;

    @Column(name = "system_prompt_text", nullable = false, columnDefinition = "TEXT")
    private String systemPromptText;

    @Column(name = "user_prompt_text", nullable = false, columnDefinition = "TEXT")
    private String userPromptText;

    @Column(name = "ai_provider", nullable = false, length = 50)
    private String aiProvider;

    @Column(name = "model_name", nullable = false, length = 100)
    private String modelName;

    @Column(name = "result_snapshot", columnDefinition = "jsonb")
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> resultSnapshot;

    @Column(name = "result_raw", columnDefinition = "TEXT")
    private String resultRaw;

    @Column(name = "error_message", columnDefinition = "TEXT")
    private String errorMessage;

    @Column(name = "requested_at", nullable = false)
    private Instant requestedAt;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "finished_at")
    private Instant finishedAt;


    public AiPromptRequest(Long memberId,
                           Long introductionId,
                           Map<String, Object> profileSnapshot,
                           String aiProvider,
                           String modelName,
                           String systemPromptText,
                           String userPromptText) {
        Assert.notNull(memberId, "memberId must not be null");
        Assert.notNull(introductionId, "introductionId must not be null");
        Assert.notNull(profileSnapshot, "profileSnapshot must not be null");
        Assert.hasText(aiProvider, "aiProvider must not be empty");
        Assert.hasText(modelName, "modelName must not be empty");
        Assert.hasText(systemPromptText, "systemPromptText must not be empty");
        Assert.hasText(userPromptText, "userPromptText must not be empty");

        this.memberId = memberId;
        this.introductionId = introductionId;
        this.profileSnapshot = profileSnapshot;
        this.aiProvider = aiProvider;
        this.modelName = modelName;
        this.systemPromptText = systemPromptText;
        this.userPromptText = userPromptText;
        this.status = RequestStatus.PENDING;
        this.requestedAt = Instant.now();
    }

    public void start() {
        this.status = RequestStatus.RUNNING;
        this.startedAt = Instant.now();
    }

    public void complete(Map<String, Object> resultSnapshot, String resultRaw) {
        this.status = RequestStatus.SUCCEEDED;
        this.resultSnapshot = resultSnapshot;
        this.resultRaw = resultRaw;
        this.finishedAt = Instant.now();
    }

    public void fail(String errorMessage) {
        this.status = RequestStatus.FAILED;
        this.errorMessage = errorMessage;
        this.finishedAt = Instant.now();
    }

    public void cancel() {
        this.status = RequestStatus.CANCELED;
        this.finishedAt = Instant.now();
    }

    public boolean isPending() {
        return this.status == RequestStatus.PENDING;
    }

    public boolean isRunning() {
        return this.status == RequestStatus.RUNNING;
    }

    public boolean isCompleted() {
        return this.status == RequestStatus.SUCCEEDED
               || this.status == RequestStatus.FAILED
               || this.status == RequestStatus.CANCELED;
    }

}
