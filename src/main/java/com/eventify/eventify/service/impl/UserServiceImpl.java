package com.eventify.eventify.service.impl;

import com.eventify.eventify.dto.request.UserRegisterRequest;
import com.eventify.eventify.dto.request.UserUpdateRequest;
import com.eventify.eventify.dto.response.UserResponse;
import com.eventify.eventify.entity.Role;
import com.eventify.eventify.entity.User;
import com.eventify.eventify.exception.NotFoundException;
import com.eventify.eventify.mapper.UserMapper;
import com.eventify.eventify.repository.UserRepository;
import com.eventify.eventify.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse save(UserRegisterRequest userRequest) {
        User user = userMapper.toEntity(userRequest);

        user.setRole(Role.ROLE_USER);

        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        User userSaved = userRepository.save(user);
        return userMapper.toResponse(userSaved);
    }

    @Override
    public UserResponse getEventById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'id " + id));
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse findByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'email " + email));
        return userMapper.toResponse(user);
    }

    @Override
    public UUID getUserIdByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'email " + email));
        return user.getId();
    }

    @Override
    public UserResponse update(UUID id, UserUpdateRequest userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'id " + id));

        if (userRequest.getEmail() != null && !userRequest.getEmail().trim().isEmpty()) {
            user.setEmail(userRequest.getEmail());
        }
        if (userRequest.getName() != null && !userRequest.getName().trim().isEmpty()) {
            user.setName(userRequest.getName());
        }
        if (userRequest.getPassword() != null && !userRequest.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }

        User updatedUser = userRepository.save(user);
        return userMapper.toResponse(updatedUser);
    }

    @Override
    public String delete(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'id " + id));

        userRepository.deleteById(id);
        return "Utilisateur supprimé avec succès";
    }

    @Override
    public Page<UserResponse> getAll(Pageable pageable) {
        Page<User> page = userRepository.findAll(pageable);

        if (page.getTotalElements() < 1) {
            throw new NotFoundException("Aucun utilisateur trouvé");
        }

        return page.map(userMapper::toResponse);
    }

    @Override
    public UserResponse updateRole(UUID id, String role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aucun utilisateur trouvé avec l'id " + id));

        if (role != null && !role.trim().isEmpty()) {
            try {
                Role newRole = Role.valueOf(role.trim().toUpperCase());
                user.setRole(newRole);
                User updatedUser = userRepository.save(user);
                return userMapper.toResponse(updatedUser);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Rôle invalide: " + role);
            }
        }

        throw new IllegalArgumentException("Le rôle ne peut pas être vide");
    }
}