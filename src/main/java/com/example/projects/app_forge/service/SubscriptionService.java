package com.example.projects.app_forge.service;

import com.example.projects.app_forge.dto.subscription.CheckoutRequest;
import com.example.projects.app_forge.dto.subscription.CheckoutResponse;
import com.example.projects.app_forge.dto.subscription.PortalResponse;
import com.example.projects.app_forge.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
