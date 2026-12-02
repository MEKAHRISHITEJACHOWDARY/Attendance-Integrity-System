package com.integritylabs.attendsecure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AttendanceAnalyticsResponse;
import com.integritylabs.attendsecure.entity.Subject;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import com.integritylabs.attendsecure.repository.SubjectRepository;
import com.integritylabs.attendsecure.service.AttendanceAnalyticsService;

@RestController
@RequestMapping("/api/v1/analytics")
public class AttendanceAnalyticsController {

    private final AttendanceAnalyticsService attendanceAnalyticsService;
    private final SubjectRepository subjectRepository;

    public AttendanceAnalyticsController(
            AttendanceAnalyticsService attendanceAnalyticsService,
            SubjectRepository subjectRepository) {

        this.attendanceAnalyticsService = attendanceAnalyticsService;
        this.subjectRepository = subjectRepository;
    }

    @PreAuthorize("hasRole('ADMIN') or @access.teaches(authentication, #subjectId)")
    @GetMapping("/attendance/{subjectId}")
    public ResponseEntity<AttendanceAnalyticsResponse> getSubjectAnalytics(
            @PathVariable Long subjectId) {

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        long present = attendanceAnalyticsService
                .getPresentCount(subjectId);

        long absent = attendanceAnalyticsService
                .getAbsentCount(subjectId);

        long total = present + absent;

        double percentage;

        if (total == 0) {
            percentage = 0.0;
        } else {
            percentage = (present * 100.0) / total;
        }

        AttendanceAnalyticsResponse response = new AttendanceAnalyticsResponse();

        response.setSubjectId(subjectId);

        response.setSubjectName(
                subject.getSubjectName());

        response.setTotalStudents(
                (int) total);

        response.setPresentStudents(
                (int) present);

        response.setAbsentStudents(
                (int) absent);

        response.setAttendancePercentage(
                Math.round(percentage * 100.0) / 100.0);

        return ResponseEntity.ok(response);
    }

}