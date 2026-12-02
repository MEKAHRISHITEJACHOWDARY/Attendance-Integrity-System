package com.integritylabs.attendsecure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AdminDashboardResponse;
import com.integritylabs.attendsecure.service.AdminDashboardService;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminDashboardController {


    private final AdminDashboardService adminDashboardService;


    public AdminDashboardController(
            AdminDashboardService adminDashboardService) {

        this.adminDashboardService = adminDashboardService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {


        return ResponseEntity.ok(
                adminDashboardService.getDashboard()
        );
    }

}