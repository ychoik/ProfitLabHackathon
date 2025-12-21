package com.open.backend.baseline.support.web;

import com.open.backend.baseline.common.exception.ForbiddenException;
import com.open.backend.baseline.common.exception.UnauthorizedException;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.util.Arrays;
import java.util.Set;

import static com.open.backend.baseline.common.constant.Const.AUTH_HEADER;

@Component
public class CurrentUserArgumentResolver implements HandlerMethodArgumentResolver {


    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(CurrentUser.class)
               && parameter.getParameterType().equals(AuthenticatedUser.class);
    }

    @Override
    public Object resolveArgument(
            MethodParameter parameter,
            ModelAndViewContainer mavContainer,
            NativeWebRequest webRequest,
            WebDataBinderFactory binderFactory
    ) {
        CurrentUser ann = parameter.getParameterAnnotation(CurrentUser.class);
        boolean required = ann == null || ann.required();

        String token = webRequest.getHeader(AUTH_HEADER);

        if (!required && (token == null || token.isBlank())) {
            return null;
        }

        if (token == null || token.isBlank()) {
            throw new UnauthorizedException("Token header is required");
        }

        AuthenticatedUser user = authenticate(token);

        String[] requiredRoles = ann.roles();
        if (requiredRoles != null && requiredRoles.length > 0) {
            boolean hasAny = Arrays.stream(requiredRoles).anyMatch(r -> user.getRoles().contains(r));
            if (!hasAny) {
                throw new ForbiddenException("Insufficient privileges");
            }
        }

        return user;
    }

    //FIXME: 임시
    private AuthenticatedUser authenticate(String token) {
        Long userId;
        try {
            userId = extractUserIdFromToken(token);
        } catch (NumberFormatException e) {
            throw new UnauthorizedException("Invalid token");
        }
        if (userId == 1L) {
            return new AuthenticatedUser(token, 1L, Set.of("ADMIN", "USER"));
        }
        return new AuthenticatedUser(token, userId, Set.of("USER"));
    }

    private Long extractUserIdFromToken(String token) {
        return Long.valueOf(token);
    }

}
