package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.User;
import com.testrocket.library_system_rocket.persistance.repository.IUserRepository;
import com.testrocket.library_system_rocket.service.IUserService;
import com.testrocket.library_system_rocket.web.dto.request.UserRequest;
import com.testrocket.library_system_rocket.web.dto.response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService implements IUserService {
    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public int create(UserRequest userRequest) {
        User user = toEntity(userRequest);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public UserResponse getById(Long userId) {
        User user = userRepository.findById(userId);
        return user == null ? null : toResponse(user);
    }

    @Override
    public List<UserResponse> getAll() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getByUsername(String username) {
        User user = userRepository.findByUsername(username);
        if (user != null) {
            return toResponse(user);
        }
        return null;
    }

    @Override
    public UserResponse login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return toResponse(user);
        }
        return null;
    }

    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }

    private User toEntity(UserRequest userRequest) {
        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setStatus(userRequest.getStatus());
        user.setRoleId(userRequest.getRoleId());
        return user;
    }
}
