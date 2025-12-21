package com.open.backend.baseline.common.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public final class NotFoundException extends ApiException {
    private final Map<String, Object> props;

    public NotFoundException(String message) {
        this(message, Map.of());
    }

    public NotFoundException(String message, Map<String, Object> props) {
        super(message);
        this.props = Map.copyOf(props);
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.NOT_FOUND;
    }

    @Override
    public String title() {
        return "Not found";
    }

    @Override
    public Map<String, Object> properties() {
        return props;
    }
}
