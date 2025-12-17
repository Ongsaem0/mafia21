package com.tanduu.mafiatest.global.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")               // 1. 모든 API 경로에 대해
                .allowedOriginPatterns("*")      // 2. 모든 출처 허용 (개발 단계용, 배포 시엔 프론트 도메인만)
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 3. 허용할 HTTP 메서드
                .allowedHeaders("*")
                .allowCredentials(true)          // 4. 쿠키/인증 정보 포함 허용 (로그인 시 필수)
                .maxAge(3600);
    }
}
