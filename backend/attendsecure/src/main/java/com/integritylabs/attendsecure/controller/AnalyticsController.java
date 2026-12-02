package com.integritylabs.attendsecure.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.analytics.FacultyAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.LowAttendanceResponse;
import com.integritylabs.attendsecure.dto.analytics.OverallAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.StudentAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.SubjectAnalyticsResponse;
import com.integritylabs.attendsecure.dto.analytics.TopStudentResponse;
import com.integritylabs.attendsecure.service.AnalyticsService;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/overall")
    public ResponseEntity<OverallAnalyticsResponse> getOverallAnalytics() {

        OverallAnalyticsResponse response = analyticsService.getOverallAnalytics();

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('ADMIN') or @access.teaches(authentication, #subjectId)")
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<SubjectAnalyticsResponse> getSubjectAnalytics(
            @PathVariable Long subjectId) {

        return ResponseEntity.ok(
                analyticsService.getSubjectAnalytics(subjectId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<StudentAnalyticsResponse> getStudentAnalytics(
            @PathVariable Long studentId) {

        StudentAnalyticsResponse response = analyticsService.getStudentAnalytics(studentId);

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #facultyId)")
    @GetMapping("/faculty/{facultyId}")
    public ResponseEntity<FacultyAnalyticsResponse> getFacultyAnalytics(
            @PathVariable Long facultyId) {

        FacultyAnalyticsResponse response = analyticsService.getFacultyAnalytics(facultyId);

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @GetMapping("/low-attendance")
    public ResponseEntity<List<LowAttendanceResponse>> getLowAttendanceStudents() {

        List<LowAttendanceResponse> response = analyticsService.getLowAttendanceStudents();

        return ResponseEntity.ok(response);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @GetMapping("/top-students")
    public ResponseEntity<List<TopStudentResponse>> getTopStudents() {

        List<TopStudentResponse> response = analyticsService.getTopStudents();

        return ResponseEntity.ok(response);
    }
}