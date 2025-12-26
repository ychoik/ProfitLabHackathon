package com.open.backend.baseline.support.app;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record AppProperties(
        File file,
        Server server
) {
    //FIXME: 여기에서 설정?
    public record File(Storage storage) {
        public record Storage(String localRoot) {
        }
    }

    public record Server(String baseUrl, String frontendBaseUrl) {
    }
}