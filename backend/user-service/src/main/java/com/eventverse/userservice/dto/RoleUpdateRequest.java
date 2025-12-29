package com.eventverse.userservice.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public class RoleUpdateRequest {

    @NotEmpty
    private Set<String> roles;

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}

