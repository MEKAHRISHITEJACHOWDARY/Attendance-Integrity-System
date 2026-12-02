package com.integritylabs.attendsecure.service;

import org.springframework.stereotype.Service;

import com.integritylabs.attendsecure.dto.HealthResponse;

@Service
public class HealthService {

    public HealthResponse getHealthStatus() {

        return new HealthResponse(
                "UP",
                "AttendSecure",
                "1.0.0",
                "Backend is running successfully!"
        );

    }
}