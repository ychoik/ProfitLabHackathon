package com.open.backend.baseline.support.web;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static com.open.backend.baseline.common.constant.Const.APP_STARTED_AT_HEADER;
import static com.open.backend.baseline.common.constant.Const.APP_VERSION_HEADER;
import static com.open.backend.baseline.common.constant.Const.REQUEST_ID_HEADER;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("https://5open-api.kro.kr")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .allowedHeaders("*")
                .exposedHeaders(
                        APP_VERSION_HEADER,
                        APP_STARTED_AT_HEADER,
                        REQUEST_ID_HEADER,
                        "Location"
                );
    }

}
