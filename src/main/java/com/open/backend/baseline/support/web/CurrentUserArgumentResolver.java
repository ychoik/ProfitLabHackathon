package com.open.backend.baseline.support.web;

import com.open.backend.baseline.common.exception.ForbiddenException;
import com.open.backend.baseline.common.exception.UnauthorizedException;
import com.open.backend.baseline.support.security.AuthenticatedUser;
import com.open.backend.baseline.support.security.CurrentUser;
import com.open.backend.baseline.support.security.UserAuthenticator;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.util.Arrays;

import static com.open.backend.baseline.common.constant.Const.AUTH_HEADER;

@Component
@RequiredArgsConstructor
public class CurrentUserArgumentResolver implements HandlerMethodArgumentResolver {

    private final UserAuthenticator userAuthenticator;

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

        AuthenticatedUser user = userAuthenticator.authenticate(token);

        String[] requiredRoles = ann.roles();
        if (requiredRoles != null && requiredRoles.length > 0) {
            boolean hasAny = Arrays.stream(requiredRoles).anyMatch(r -> user.getRoles().contains(r));
            if (!hasAny) {
                throw new ForbiddenException("Insufficient privileges");
            }
        }

        return user;
    }

}
