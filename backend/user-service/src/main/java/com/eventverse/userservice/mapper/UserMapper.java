package com.eventverse.userservice.mapper;

import com.eventverse.userservice.dto.UserResponse;
import com.eventverse.userservice.model.AppUser;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRoles(),
                user.getCreatedAt()
        );
    }
}

