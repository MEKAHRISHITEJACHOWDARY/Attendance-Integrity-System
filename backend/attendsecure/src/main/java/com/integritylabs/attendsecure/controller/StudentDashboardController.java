package com.integritylabs.attendsecure.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.dashboard.StudentDashboardResponse;
import com.integritylabs.attendsecure.service.StudentDashboardService;



@RestController
@RequestMapping("/api/v1/student")
public class StudentDashboardController {


    private final StudentDashboardService studentDashboardService;


    public StudentDashboardController(
            StudentDashboardService studentDashboardService
    ) {
        this.studentDashboardService = studentDashboardService;
    }



    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/{studentId}/dashboard")
    public ResponseEntity<StudentDashboardResponse> getStudentDashboard(
            @PathVariable Long studentId
    ) {


        StudentDashboardResponse response =
                studentDashboardService
                        .getStudentDashboard(studentId);


        return ResponseEntity.ok(response);
    }
}