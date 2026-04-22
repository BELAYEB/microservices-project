package com.microservices.evaluation.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String role = request.getHeader("X-User-Role");
        String method = request.getMethod();

        if (role == null || role.isEmpty()) {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return false;
        }

        if ("GET".equalsIgnoreCase(method)) return true;

        if ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method)) {
            if ("ADMIN".equalsIgnoreCase(role) || "TEACHER".equalsIgnoreCase(role)) return true;
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return false;
        }

        if ("DELETE".equalsIgnoreCase(method)) {
            if ("ADMIN".equalsIgnoreCase(role)) return true;
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return false;
        }
        return true;
    }
}
