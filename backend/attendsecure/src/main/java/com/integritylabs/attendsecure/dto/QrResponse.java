package com.integritylabs.attendsecure.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QrResponse {

    private Long qrSessionId;

    private String qrCode;

    private String qrImage;

    private Long facultyId;

    private Long subjectId;

    private LocalDateTime generatedAt;

    private LocalDateTime expiresAt;

    private boolean active;

}