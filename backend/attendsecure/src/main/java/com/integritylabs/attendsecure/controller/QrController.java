package com.integritylabs.attendsecure.controller;

import org.springframework.security.core.Authentication;
import com.integritylabs.attendsecure.repository.StudentRepository;
import com.integritylabs.attendsecure.exception.ResourceNotFoundException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.integritylabs.attendsecure.dto.AttendanceResponse;
import com.integritylabs.attendsecure.dto.QrGenerateRequest;
import com.integritylabs.attendsecure.dto.QrResponse;
import com.integritylabs.attendsecure.dto.QrValidateRequest;
import com.integritylabs.attendsecure.service.QrService;

@RestController
@RequestMapping("/api/v1/qr")
public class QrController {


    private final QrService qrService;


    private final StudentRepository studentRepository;

    public QrController(QrService qrService, StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        this.qrService = qrService;
    }
    @PreAuthorize("hasRole('ADMIN') or @access.isFaculty(authentication, #request.facultyId)")
@PostMapping("/generate")
public ResponseEntity<QrResponse> generateQr(
        @RequestBody QrGenerateRequest request) {

    return ResponseEntity.ok(
            qrService.generateQr(request)
    );
}
    @PreAuthorize("hasRole('STUDENT')")
@PostMapping("/validate")
public ResponseEntity<AttendanceResponse> validateQr(
        @RequestBody QrValidateRequest request,
        Authentication authentication) {
    // The student is whoever is logged in; any studentId in the body is ignored.
    request.setStudentId(studentRepository.findByEmail(authentication.getName())
            .orElseThrow(() -> new ResourceNotFoundException("Student not found"))
            .getStudentId());

    return ResponseEntity.ok(
            qrService.validateQr(request)
    );
}
}