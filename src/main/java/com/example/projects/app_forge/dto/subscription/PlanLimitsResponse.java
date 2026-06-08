package com.example.projects.app_forge.dto.subscription;

public record PlanLimitsResponse(
        String planName,
        int maxTokensPerDay,
        int maxProjects,
        Boolean unlimitedAi
) {
}
