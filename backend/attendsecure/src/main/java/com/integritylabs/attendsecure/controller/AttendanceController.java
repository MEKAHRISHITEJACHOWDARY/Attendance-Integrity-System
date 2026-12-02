package com.integritylabs.attendsecure.controller;

import com.integritylabs.attendsecure.dto.AttendanceCorrectionRequest;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AttendancePercentageResponse;
import com.integritylabs.attendsecure.dto.AttendanceRequest;
import com.integritylabs.attendsecure.dto.AttendanceResponse;
import com.integritylabs.attendsecure.entity.Attendance;
import com.integritylabs.attendsecure.service.AttendanceService;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    
    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #request.facultyId)")
    @PostMapping
    public ResponseEntity<AttendanceResponse> createAttendance(
            @RequestBody AttendanceRequest request) {

        return ResponseEntity.ok(
                attendanceService.createAttendance(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {

        return ResponseEntity.ok(
                attendanceService.getAllAttendance());
    }

    @PreAuthorize("hasRole('ADMIN') or @access.ownsAttendance(authentication, #id)")
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponse> getAttendanceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<AttendanceResponse> updateAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceRequest request) {

        return ResponseEntity.ok(
                attendanceService.updateAttendance(id, request));
    }
    @PreAuthorize("hasRole('ADMIN') or @access.ownsAttendance(authentication, #id)")
    @PatchMapping("/{id}/status")
    public ResponseEntity<AttendanceResponse> correctAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceCorrectionRequest request) {
        return ResponseEntity.ok(
                attendanceService.correctAttendance(id, request));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAttendance(
            @PathVariable Long id) {

        attendanceService.deleteAttendance(id);

        return ResponseEntity.ok(
                "Attendance deleted successfully.");
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentAttendance(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                attendanceService.getStudentAttendance(studentId));
    }

    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #facultyId)")
    @GetMapping("/faculty/{facultyId}")
    public ResponseEntity<List<AttendanceResponse>> getFacultyAttendance(
            @PathVariable Long facultyId) {

        return ResponseEntity.ok(
                attendanceService.getFacultyAttendance(facultyId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY') or @access.isStudent(authentication, #studentId)")
    @GetMapping("/student/{studentId}/percentage")
    public ResponseEntity<AttendancePercentageResponse> getAttendancePercentage(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                attendanceService.getAttendancePercentage(studentId));
    }

    @PreAuthorize("hasRole('ADMIN') or @access.teaches(authentication, #subjectId)")
    @GetMapping("/subject/{subjectId}")
    public List<AttendanceResponse> getSubjectAttendance(@PathVariable Long subjectId) {

        return attendanceService.getSubjectAttendance(subjectId);

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/page")
    public Page<AttendanceResponse> getAttendance(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return attendanceService.getAttendance(page, size);
    }

}