package com.eventverse.userservice.service;

import com.eventverse.security.jwt.JwtService;
import com.eventverse.userservice.dto.AuthResponse;
import com.eventverse.userservice.dto.LoginRequest;
import com.eventverse.userservice.dto.RegisterRequest;
import com.eventverse.userservice.dto.UserResponse;
import com.eventverse.userservice.mapper.UserMapper;
import com.eventverse.userservice.model.AppUser;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final UserMapper mapper;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       UserService userService,
                       UserMapper mapper) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
        this.mapper = mapper;
    }

    public AuthResponse register(RegisterRequest request, Set<String> roles) {
        AppUser user = userService.createUser(request, roles);
        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        AppUser user = userService.findByEmail(request.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable"));
        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(AppUser user) {
        String token = jwtService.generateToken(
                user.getEmail(),
                user.getId(),
                user.getRoles(),
                Map.of("fullName", user.getFullName())
        );
        UserResponse userResponse = mapper.toResponse(user);
        return new AuthResponse(token, userResponse);
    }
}

