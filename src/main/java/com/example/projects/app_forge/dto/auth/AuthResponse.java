package com.example.projects.app_forge.dto.auth;

// Records are immutable: No one can change these and these only have getters not setters unlike classes
public record AuthResponse(
        String token,
        UserProfileResponse user) {
}
