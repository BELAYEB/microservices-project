package com.microservices.student.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.List;

/**
 * Interceptor to enforce Role-Based Access Control (RBAC).
 * Trusts the X-User-Role header injected by the API Gateway.
 */
@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String role = request.getHeader("X-User-Role");
        String method = request.getMethod();

        // If no role header is present, the request bypassed the gateway
        if (role == null || role.isEmpty()) {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return false;
        }

        // GET requests are allowed for all authenticated users
        if ("GET".equalsIgnoreCase(method)) {
            return true;
        }

        // POST, PUT are allowed for ADMIN and TEACHER
        if ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method)) {
            if ("ADMIN".equalsIgnoreCase(role) || "TEACHER".equalsIgnoreCase(role)) {
                return true;
            } else {
                response.setStatus(HttpStatus.FORBIDDEN.value());
                return false;
            }
        }

        // DELETE is allowed only for ADMIN
        if ("DELETE".equalsIgnoreCase(method)) {
            if ("ADMIN".equalsIgnoreCase(role)) {
                return true;
            } else {
                response.setStatus(HttpStatus.FORBIDDEN.value());
                return false;
            }
        }

        return true;
    }
}
