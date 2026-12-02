package com.integritylabs.attendsecure.dto;

import lombok.Getter;
import lombok.Setter;

import com.integritylabs.attendsecure.enums.AttendanceStatus;

@Getter
@Setter
public class AttendanceCorrectionRequest {
    private AttendanceStatus status;
    private String reason;
}
