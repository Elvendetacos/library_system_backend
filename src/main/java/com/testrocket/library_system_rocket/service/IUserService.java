package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.web.dto.request.UserRequest;
import com.testrocket.library_system_rocket.web.dto.response.UserResponse;

import java.util.List;

public interface IUserService {
    int create(UserRequest userRequest);
    UserResponse getById(Long userId);
    List<UserResponse> getAll();
    UserResponse getByUsername(String username);
    UserResponse login(String username, String password);
}
