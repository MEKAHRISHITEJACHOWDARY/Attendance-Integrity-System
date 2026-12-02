package com.integritylabs.attendsecure.dto;

public class TrustScoreResponse {

    private Long studentId;
    private Double trustScore;
    private String status;


    public TrustScoreResponse(Long studentId, Double trustScore, String status) {
        this.studentId = studentId;
        this.trustScore = trustScore;
        this.status = status;
    }


    public Long getStudentId() {
        return studentId;
    }

    public Double getTrustScore() {
        return trustScore;
    }

    public String getStatus() {
        return status;
    }
}