package com.open.backend.baseline.support.security;

import lombok.Getter;

import java.util.Set;

@Getter
public class AuthenticatedUser {

    private final String token;
    // FIXME: 필요한 사용자 정보 추가
    private final Long userId;

    private final Set<String> roles;

    public AuthenticatedUser(String token, Long userId, Set<String> roles) {
        this.token = token;
        this.userId = userId;
        this.roles = roles;
    }

}
