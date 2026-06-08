package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.subscription.PlanLimitsResponse;
import com.example.projects.app_forge.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
