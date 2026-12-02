package com.integritylabs.attendsecure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AttendanceSummaryResponse;
import com.integritylabs.attendsecure.service.AttendanceSummaryService;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceSummaryController {


    private final AttendanceSummaryService attendanceSummaryService;


    public AttendanceSummaryController(
            AttendanceSummaryService attendanceSummaryService) {

        this.attendanceSummaryService = attendanceSummaryService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/student/{studentId}/summary")
    public ResponseEntity<AttendanceSummaryResponse> 
            getStudentAttendanceSummary(
                    @PathVariable Long studentId) {


        return ResponseEntity.ok(
                attendanceSummaryService
                        .getStudentSummary(studentId)
        );
    }

}