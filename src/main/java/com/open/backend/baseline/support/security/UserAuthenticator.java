package com.open.backend.baseline.support.security;

public interface UserAuthenticator {

    AuthenticatedUser authenticate(String token);

}
