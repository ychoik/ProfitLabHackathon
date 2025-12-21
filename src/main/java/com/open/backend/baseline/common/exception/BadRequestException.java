package com.open.backend.baseline.common.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public final class BadRequestException extends ApiException {
    private final Map<String, Object> props;

    public BadRequestException(String message) {
        this(message, Map.of());
    }

    public BadRequestException(String message, Map<String, Object> props) {
        super(message);
        this.props = Map.copyOf(props);
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.BAD_REQUEST;
    }

    @Override
    public String title() {
        return "Bad request";
    }

    @Override
    public Map<String, Object> properties() {
        return props;
    }
}
