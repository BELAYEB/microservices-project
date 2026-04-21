package com.microservices.auth.mapper;

import com.microservices.auth.dto.RegistrationRequest;
import com.microservices.auth.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

/**
 * Maps between Auth DTOs and entities.
 * SRP: Service handles business logic, mapper handles data transformation.
 */
@Component
@RequiredArgsConstructor
public class AuthMapper {

    private final PasswordEncoder passwordEncoder;

    public User toUserEntity(RegistrationRequest request) {
        return User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(request.getRole())
                .enabled(true)
                .build();
    }
}
