package com.example.shortmovies.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;

/**
 * Swagger/OpenAPI 配置类（适配Knife4j）
 * 用于配置接口文档的基础信息、全局鉴权参数等
 *
 * @author Ray
 * @see <a href="https://doc.xiaominfo.com/docs/quickstart">knife4j快速开始</a>
 * @since 2023/2/17
 */
@Configuration
@Slf4j
@RequiredArgsConstructor
public class SwaggerConfig {

    private final Environment environment;

    /**
     * 配置接口文档的基础信息（标题、版本等）
     */
    @Bean
    public OpenAPI openApi() {
        // 从配置文件读取项目版本，默认1.0.0
        String appVersion = environment.getProperty("project.version", "1.0.0");

        // 配置全局Token鉴权方案（Bearer Token）
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .name(HttpHeaders.AUTHORIZATION);

        // 构建OpenAPI核心配置
        return new OpenAPI()
                // 接口文档基础信息
                .info(new Info()
                        .title("短视频系统接口文档")  // 适配你的项目名称
                        .description("短视频系统的所有接口说明，包含用户登录、数据查询等功能")
                        .version(appVersion))
                // 配置组件（含鉴权方案）
                .components(new Components().addSecuritySchemes("BearerToken", securityScheme))
                // 全局添加鉴权要求（默认所有接口需要Token）
                .addSecurityItem(new SecurityRequirement().addList("BearerToken"));
    }

    /**
     * 全局自定义扩展：排除指定接口的鉴权参数
     * 例如登录、验证码接口不需要Token验证
     */
    @Bean
    public GlobalOpenApiCustomizer globalOpenApiCustomizer() {
        return openApi -> {
            if (openApi.getPaths() != null) {
                openApi.getPaths().forEach((path, pathItem) -> {
                    // 排除不需要鉴权的接口（根据你的实际接口路径调整）
                    // 适配你之前的登录接口路径：/login
                    boolean isExcludePath = "/login".equals(path)
                            || "/captcha".equals(path)
                            || "/reader/login".equals(path)
                            || "/reader/captcha".equals(path);

                    if (isExcludePath) {
                        // 清空该接口的鉴权要求
                        return;
                    }
                });
            }
        };
    }
}