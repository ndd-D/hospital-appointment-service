package com.ndd.hospitalclient.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ndd.hospitalclient.utils.JwtUtils;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    // 注入JSON工具类（统一响应格式）
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();

        // ========== 优化1：统一管理排除的接口（避免硬编码） ==========
        if (isExcludedPath(requestURI)) {
            return true;
        }

        // ========== 优化2：Token提取与校验 ==========
        String token = request.getHeader("Authorization");
        // 1. Token为空/格式错误
        if (token == null || !token.startsWith("Bearer ")) {
            returnErrorResponse(response, 401, "Token为空或格式错误（需以Bearer 开头）");
            return false;
        }

        // 2. 提取Token（去掉Bearer 前缀）
        token = token.substring(7).trim();
        if (token.isEmpty()) {
            returnErrorResponse(response, 401, "Token不能为空");
            return false;
        }

        // 3. 校验Token（需确保JwtUtils.validateToken方法正确实现）
        try {
            if (!JwtUtils.validateToken(token)) {
                returnErrorResponse(response, 401, "Token无效或已过期");
                return false;
            }
        } catch (Exception e) {
            // 捕获Token解析异常（如签名错误、格式错误）
            returnErrorResponse(response, 401, "Token解析失败：" + e.getMessage());
            return false;
        }

        // Token校验通过，放行
        return true;
    }

    /**
     * 判断是否为排除的接口（统一管理，便于维护）
     */
    private boolean isExcludedPath(String requestURI) {
        return "/doctor/login".equals(requestURI)
                || "/doctor/register".equals(requestURI)
                || "/admin/login".equals(requestURI); // 补充admin登录排除（和WebMvcConfig对应）
    }

    /**
     * 统一返回错误响应（JSON格式，编码+类型标准化）
     */
    private void returnErrorResponse(HttpServletResponse response, int code, String message) throws IOException {
        response.setStatus(code);
        // 设置响应格式为JSON，避免乱码
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");

        // 构建统一响应体
        Map<String, Object> result = new HashMap<>();
        result.put("code", code);
        result.put("message", message);

        // 写入响应
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}