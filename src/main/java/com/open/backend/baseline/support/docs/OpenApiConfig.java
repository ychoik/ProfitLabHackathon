package com.open.backend.baseline.support.docs;

import com.open.backend.baseline.support.app.AppVersionProvider;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.open.backend.baseline.common.constant.Const.AUTH_HEADER;
import static com.open.backend.baseline.common.constant.Const.USER_TOKEN_SCHEME;

@Configuration
@RequiredArgsConstructor
public class OpenApiConfig {

    private final AppVersionProvider appVersionProvider;

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .addServersItem(new Server().url(appVersionProvider.getBaseUrl()))
                .info(new Info()
                        .title("Baseline API")
                        .version(appVersionProvider.getVersion())
                        .description("""
                                서버 시작 시간(KST): %s
                                """.formatted(appVersionProvider.getStartedAtKst()))
                )
                .components(new Components()
                        .addSecuritySchemes(USER_TOKEN_SCHEME,
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.APIKEY)
                                        .in(SecurityScheme.In.HEADER)
                                        .name(AUTH_HEADER)
                        )
                );
    }

}
