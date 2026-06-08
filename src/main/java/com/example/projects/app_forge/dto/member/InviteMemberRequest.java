package com.example.projects.app_forge.dto.member;
import com.example.projects.app_forge.entity.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
