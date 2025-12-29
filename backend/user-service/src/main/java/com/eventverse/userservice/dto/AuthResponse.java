package com.eventverse.userservice.dto;

public class AuthResponse {

    private String token;
    private String email;
    private String role;
    private UserResponse user;

    public AuthResponse() {
    }

    public AuthResponse(String token, UserResponse user) {
        this.token = token;
        this.user = user;
        this.email = user.getEmail();
        // Extraire le premier rôle (enlever le préfixe ROLE_ si présent)
        this.role = user.getRoles().stream()
                .findFirst()
                .map(r -> r.replace("ROLE_", ""))
                .orElse("CLIENT");
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }
}

