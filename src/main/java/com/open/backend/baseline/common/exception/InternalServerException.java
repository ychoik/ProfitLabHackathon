package com.open.backend.baseline.common.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class InternalServerException extends ApiException {
    private final Map<String, Object> props;

    public InternalServerException(String message) {
        this(message, Map.of());
    }

    protected InternalServerException(String message, Map<String, Object> props) {
        super(message);
        this.props = props;
    }

    @Override
    public HttpStatus status() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    @Override
    public String title() {
        return "internal server error";
    }

    @Override
    public Map<String, Object> properties() {
        return props;
    }

}
