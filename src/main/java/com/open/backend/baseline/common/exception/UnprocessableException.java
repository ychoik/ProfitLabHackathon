package com.open.backend.baseline.common.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public final class UnprocessableException extends ApiException {
    private final Map<String, Object> props;

    public UnprocessableException(String message) {
        this(message, Map.of());
    }

    public UnprocessableException(String message, Map<String, Object> props) {
        super(message);
        this.props = Map.copyOf(props);
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.UNPROCESSABLE_ENTITY;
    }

    @Override
    public String title() {
        return "Unprocessable entity";
    }

    @Override
    public Map<String, Object> properties() {
        return props;
    }
}
