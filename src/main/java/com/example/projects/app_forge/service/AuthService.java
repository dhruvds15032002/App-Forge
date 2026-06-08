package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.auth.AuthResponse;
import com.example.projects.app_forge.dto.auth.LoginRequest;
import com.example.projects.app_forge.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
