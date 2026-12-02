package com.integritylabs.attendsecure.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AttendanceVerificationResponse;
import com.integritylabs.attendsecure.service.AttendanceVerificationService;

@RestController
@RequestMapping("/api/v1/verifications")
public class AttendanceVerificationController {


    private final AttendanceVerificationService attendanceVerificationService;


    public AttendanceVerificationController(
            AttendanceVerificationService attendanceVerificationService) {

        this.attendanceVerificationService = attendanceVerificationService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AttendanceVerificationResponse>> 
            getStudentVerifications(
                    @PathVariable Long studentId) {


        return ResponseEntity.ok(
                attendanceVerificationService
                        .getStudentVerifications(studentId)
        );
    }

}