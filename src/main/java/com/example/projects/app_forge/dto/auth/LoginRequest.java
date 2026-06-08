package com.example.projects.app_forge.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
