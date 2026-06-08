package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
