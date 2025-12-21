package com.open.backend.baseline.support.web;

import com.open.backend.baseline.support.app.AppVersionProvider;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import static com.open.backend.baseline.common.constant.Const.APP_STARTED_AT_HEADER;
import static com.open.backend.baseline.common.constant.Const.APP_VERSION_HEADER;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppVersionHeaderInterceptor implements HandlerInterceptor {

    private final AppVersionProvider provider;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        response.setHeader(APP_VERSION_HEADER, provider.getVersion());
        response.setHeader(APP_STARTED_AT_HEADER, provider.getStartedAtKst());
        return true;
    }

}
