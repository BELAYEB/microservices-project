package com.microservices.auth.service.impl;

import com.microservices.auth.dto.AuthenticationRequest;
import com.microservices.auth.dto.AuthenticationResponse;
import com.microservices.auth.dto.RegistrationRequest;
import com.microservices.auth.mapper.AuthMapper;
import com.microservices.auth.repository.UserRepository;
import com.microservices.auth.service.IAuthService;
import com.microservices.auth.service.JwtService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {
    
    private final UserRepository userRepository;
    private final AuthMapper authMapper;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    
    @Override
    public AuthenticationResponse register(RegistrationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        
        var user = authMapper.toUserEntity(request);
        userRepository.save(user);
        
        var token = jwtService.generateToken(user.getUsername(), user.getRole().name());
        return new AuthenticationResponse(token);
    }
    
    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        
        var token = jwtService.generateToken(user.getUsername(), user.getRole().name());
        return new AuthenticationResponse(token);
    }
}
