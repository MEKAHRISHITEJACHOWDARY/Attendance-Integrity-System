package com.integritylabs.attendsecure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AttendancePercentageResponse {

    private Long studentId;

    private long totalClasses;

    private long presentClasses;

    private long absentClasses;

    private double percentage;
}