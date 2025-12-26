package com.open.backend.baseline.domain.agent.application;

import com.open.backend.baseline.domain.agent.infra.AiPromptRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiPromptRequestWorker {

    private final AiPromptRequestRepository requestRepository;
    private final AiPromptRequestExecutor executor;
    private final TaskExecutor aiTaskExecutor;


    @Scheduled(fixedDelay = 500)
    public void poll() {
        Long pickedId = requestRepository.pickNextIdAndMarkRunning();
        if (pickedId == null) {
            return;
        }

        aiTaskExecutor.execute(() -> executor.execute(pickedId));
    }

}
