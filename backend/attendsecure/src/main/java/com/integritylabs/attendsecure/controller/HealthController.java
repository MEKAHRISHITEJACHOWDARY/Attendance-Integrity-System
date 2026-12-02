package com.integritylabs.attendsecure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.HealthResponse;
import com.integritylabs.attendsecure.service.HealthService;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    @Autowired
    private HealthService healthService;

    @GetMapping
    public HealthResponse getHealth() {
        return healthService.getHealthStatus();
    }

}