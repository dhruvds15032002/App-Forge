package com.example.projects.app_forge.dto.member;

import com.example.projects.app_forge.entity.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userid,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt
) {
}
