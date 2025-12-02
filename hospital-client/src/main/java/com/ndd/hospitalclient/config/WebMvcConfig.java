package com.ndd.hospitalclient.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                // ========== 优化1：拦截所有接口（按需缩小范围） ==========
                .addPathPatterns("/**")
                // ========== 优化2：排除不需要拦截的接口（和Interceptor中逻辑对齐） ==========
                .excludePathPatterns(
                        "/doctor/login",
                        "/cline/login",
                        "/cline/register",
                        "/admin/login"
                );
    }
}