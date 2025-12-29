package com.eventverse.userservice.service;

import com.eventverse.userservice.dto.RegisterRequest;
import com.eventverse.userservice.dto.UserResponse;
import com.eventverse.userservice.mapper.UserMapper;
import com.eventverse.userservice.model.AppUser;
import com.eventverse.userservice.repository.AppUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper mapper;

    public UserService(AppUserRepository repository,
                       PasswordEncoder passwordEncoder,
                       UserMapper mapper) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    public AppUser createUser(RegisterRequest request, Set<String> roles) {
        if (repository.existsByEmail(request.getEmail().toLowerCase())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
        }
        AppUser user = new AppUser();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);
        return repository.save(user);
    }

    public Optional<AppUser> findByEmail(String email) {
        return repository.findByEmail(email.toLowerCase());
    }

    public List<UserResponse> fetchUsers() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public UserResponse updateRoles(String userId, Set<String> roles) {
        AppUser user = repository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable"));
        // Vérification explicite pour éviter les warnings null
        if (user == null) {
            throw new EntityNotFoundException("Utilisateur introuvable");
        }
        user.setRoles(roles);
        return mapper.toResponse(user);
    }
}

