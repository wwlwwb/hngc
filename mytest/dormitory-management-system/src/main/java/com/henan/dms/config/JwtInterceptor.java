package com.henan.dms.config;

import com.henan.dms.utils.JWTUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * JWT 拦截器 - 优化版
 */
@Slf4j
@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行 OPTIONS 预检请求
        String method = request.getMethod();
        if ("OPTIONS".equalsIgnoreCase(method)) {
            return true;
        }

        // 从 Header 或请求参数中获取 token
        String token = request.getHeader("Authorization");
        if (token == null || token.trim().isEmpty()) {
            token = request.getParameter("token");
        }

        // 未携带 token
        if (token == null || token.trim().isEmpty()) {
            log.warn("请求未携带token: {} {}", method, request.getRequestURI());
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"status\":false,\"message\":\"未登录或登录已过期\"}");
            return false;
        }

        // 验证 token
        try {
            JWTUtils.parseToken(token);
            return true;
        } catch (Exception e) {
            log.warn("token验证失败: {}", e.getMessage());
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"status\":false,\"message\":\"token无效或已过期\"}");
            return false;
        }
    }
}
