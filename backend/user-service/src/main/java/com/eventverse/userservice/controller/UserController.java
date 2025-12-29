package com.eventverse.userservice.controller;

import com.eventverse.userservice.dto.RoleUpdateRequest;
import com.eventverse.userservice.dto.UserResponse;
import com.eventverse.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll() {
        return ResponseEntity.ok(userService.fetchUsers());
    }

    @PatchMapping("/{userId}/roles")
    public ResponseEntity<UserResponse> updateRoles(@PathVariable String userId,
                                                    @Valid @RequestBody RoleUpdateRequest request) {
        return ResponseEntity.ok(userService.updateRoles(userId, request.getRoles()));
    }
}

