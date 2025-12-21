package com.open.backend.baseline.support.app;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.info.BuildProperties;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class AppVersionProvider {

    private final BuildProperties buildProperties;
    private Instant startedAt;
    private final AppProperties appProperties;


    public String getVersion() {
        return buildProperties.getVersion();
    }

    public String getStartedAtKst() {
        return ZonedDateTime.ofInstant(startedAt, ZoneId.of("Asia/Seoul"))
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getBaseUrl() {
        return appProperties.server().baseUrl();
    }

    @PostConstruct
    void init() {
        this.startedAt = Instant.now();
    }

}
