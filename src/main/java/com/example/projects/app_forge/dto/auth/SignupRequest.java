package com.example.projects.app_forge.dto.auth;

public record SignupRequest(
        String name,
        String email,
        String password
) {
}
