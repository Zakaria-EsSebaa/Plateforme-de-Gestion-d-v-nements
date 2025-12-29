package com.eventverse.userservice.controller;

import com.eventverse.userservice.dto.AuthResponse;
import com.eventverse.userservice.dto.LoginRequest;
import com.eventverse.userservice.dto.RegisterRequest;
import com.eventverse.userservice.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        // Utiliser le rôle du request, ou CLIENT par défaut
        String role = (request.getRole() != null && !request.getRole().isBlank()) 
            ? request.getRole() 
            : "CLIENT";
        
        // Ajouter le préfixe ROLE_ si nécessaire pour Spring Security
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }
        
        Set<String> roles = Set.of(role);
        return ResponseEntity.ok(authService.register(request, roles));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}

