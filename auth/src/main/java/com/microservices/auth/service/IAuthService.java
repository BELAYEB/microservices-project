package com.microservices.auth.service;

import com.microservices.auth.dto.AuthenticationRequest;
import com.microservices.auth.dto.AuthenticationResponse;
import com.microservices.auth.dto.RegistrationRequest;

/**
 * Service interface for Authentication operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface IAuthService {

    AuthenticationResponse register(RegistrationRequest request);

    AuthenticationResponse authenticate(AuthenticationRequest request);
}
