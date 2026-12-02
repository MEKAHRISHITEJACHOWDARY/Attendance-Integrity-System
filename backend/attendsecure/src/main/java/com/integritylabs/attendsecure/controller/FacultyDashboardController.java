package com.integritylabs.attendsecure.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.FacultyDashboardResponse;
import com.integritylabs.attendsecure.service.FacultyDashboardService;


@RestController
@RequestMapping("/api/v1/faculty")
public class FacultyDashboardController {


    private final FacultyDashboardService facultyDashboardService;


    public FacultyDashboardController(
            FacultyDashboardService facultyDashboardService) {

        this.facultyDashboardService = facultyDashboardService;
    }


    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #facultyId)")
    @GetMapping("/{facultyId}/dashboard")
    public ResponseEntity<FacultyDashboardResponse> 
            getFacultyDashboard(
                    @PathVariable Long facultyId) {


        return ResponseEntity.ok(
                facultyDashboardService
                        .getFacultyDashboard(facultyId)
        );
    }

}