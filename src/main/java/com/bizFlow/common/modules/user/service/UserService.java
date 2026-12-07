package com.bizFlow.common.modules.user.service;

import com.bizFlow.common.modules.user.entity.User;
import com.bizFlow.common.modules.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import com.bizFlow.common.modules.user.dto.UserResponse;

@Service //Spring එකට මේ class එක Service Component එකක් බව හඳුන්වා දෙනවා.
@RequiredArgsConstructor //Lombok හරහා final fields සඳහා constructor එක automatically generate කරනවා.
@Transactional(readOnly = true)
//Database transaction එකක් තුළ operations execute කරනවා. මෙතැන readOnly = true නිසා Service එකේ default operations read-only ලෙස සලකනවා.
//
//පසුව user create/update කිරීමේදී write transaction එකක් වෙනම configure කරනවා.
public class UserService {

    private final UserRepository userRepository;
//මේ field එකට constructor එකක් generate වෙනවා. ඒ හරහා Spring Dependency Injection සිදු කරනවා.

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public Optional<UserResponse> getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::mapToResponse);
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().getName(),
                user.isActive(),
                user.getCreatedAt()
        );
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}