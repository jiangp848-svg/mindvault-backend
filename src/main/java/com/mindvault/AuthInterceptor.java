package com.mindvault;

/*
* 安全质检员
* */
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        // 预检请求（以后 Vue 前端跨域联调会发这种请求）直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 1. 从请求头 Authorization 里取出 Token（标准格式：Bearer eyJ...）
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            writeUnauthorized(response, "请先登录");
            return false;
        }

        // 去掉前面 "Bearer " 这 7 个字符，拿到纯 Token
        String token = authHeader.substring(7);

        // 2. 验票：解析出 userId 并暂存到这次请求里，后面 Controller 直接取
        try {
            Long userId = jwtUtil.getUserId(token);
            request.setAttribute("userId", userId);
            return true; // 放行
        } catch (Exception e) {
            writeUnauthorized(response, "登录已过期或 Token 无效");
            return false; // 拦住
        }
    }

    // 统一返回 401 未登录 JSON
    private void writeUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"message\":\"" + message + "\",\"data\":null}");
    }
}