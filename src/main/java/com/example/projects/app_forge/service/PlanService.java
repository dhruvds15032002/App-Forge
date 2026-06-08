package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();
}
