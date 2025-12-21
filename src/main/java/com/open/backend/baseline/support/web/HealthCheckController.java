package com.open.backend.baseline.support.web;

import com.open.backend.baseline.support.app.AppVersionProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
@RequiredArgsConstructor
class HealthCheckController {

    private final AppVersionProvider appVersionProvider;

    @GetMapping
    HealthCheckResponse healthCheck() {
        return new HealthCheckResponse("OK", appVersionProvider.getVersion(), appVersionProvider.getStartedAtKst());
    }

    record HealthCheckResponse(String status, String version, String startedAt) {
    }

}
