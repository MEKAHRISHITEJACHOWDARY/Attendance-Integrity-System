package com.integritylabs.attendsecure.controller;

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


    public QrController(QrService qrService) {
        this.qrService = qrService;
    }
@PostMapping("/generate")
public ResponseEntity<QrResponse> generateQr(
        @RequestBody QrGenerateRequest request) {

    return ResponseEntity.ok(
            qrService.generateQr(request)
    );
}
@PostMapping("/validate")
public ResponseEntity<AttendanceResponse> validateQr(
        @RequestBody QrValidateRequest request) {

    return ResponseEntity.ok(
            qrService.validateQr(request)
    );
}
}