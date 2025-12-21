package com.open.backend.baseline.common.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public final class ConflictException extends ApiException {
    private final Map<String, Object> props;

    public ConflictException(String message) {
        this(message, Map.of());
    }

    public ConflictException(String message, Map<String, Object> props) {
        super(message);
        this.props = Map.copyOf(props);
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.CONFLICT;
    }

    @Override
    public String title() {
        return "Conflict";
    }

    @Override
    public Map<String, Object> properties() {
        return props;
    }
}
