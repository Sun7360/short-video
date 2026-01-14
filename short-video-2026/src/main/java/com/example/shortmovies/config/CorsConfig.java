package com.example.shortmovies.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring 6.x 专用跨域配置（解决 allowCredentials=true 与 * 冲突问题）
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // 1. 关键修复：用 allowedOriginPatterns 替代 allowedOrigins（Spring 6.x 推荐）
        // 支持通配符，且兼容 allowCredentials=true
        config.addAllowedOriginPattern("http://localhost:*"); // 匹配localhost任意端口（如8081、8082）
        // 生产环境可指定具体域名：config.addAllowedOriginPattern("https://your-domain.com");

        // 2. 允许携带Cookie/token（前后端分离登录必备）
        config.setAllowCredentials(true);

        // 3. 允许所有请求方法（包含OPTIONS预检请求）
        config.addAllowedMethod(CorsConfiguration.ALL);

        // 4. 允许所有请求头（包含Authorization）
        config.addAllowedHeader(CorsConfiguration.ALL);

        // 5. 预检请求缓存1小时，减少OPTIONS请求次数
        config.setMaxAge(3600L);

        // 6. 应用到所有接口
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }

    /**
     * 补充WebMvc配置（双重保障，防止漏拦截）
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // 同样使用 originPatterns 替代 origins
                .allowedOriginPatterns("http://localhost:*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}