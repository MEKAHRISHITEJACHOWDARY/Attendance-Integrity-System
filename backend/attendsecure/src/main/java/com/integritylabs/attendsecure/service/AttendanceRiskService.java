package com.integritylabs.attendsecure.service;

import org.springframework.stereotype.Service;

@Service
public class AttendanceRiskService {


    public Double calculateRisk(
            boolean qrValid,
            boolean duplicate,
            boolean withinTimeLimit
    ) {

        double riskScore = 0.0;


        // QR validation check
        if (!qrValid) {
            riskScore += 50;
        }


        // Duplicate attendance attempt
        if (duplicate) {
            riskScore += 30;
        }


        // Time validation
        if (!withinTimeLimit) {
            riskScore += 20;
        }


        return riskScore;
    }


    public String getRiskStatus(Double riskScore) {

        if (riskScore <= 20) {
            return "TRUSTED";
        }
        else if (riskScore <= 50) {
            return "REVIEW";
        }
        else {
            return "FLAGGED";
        }
    }
}