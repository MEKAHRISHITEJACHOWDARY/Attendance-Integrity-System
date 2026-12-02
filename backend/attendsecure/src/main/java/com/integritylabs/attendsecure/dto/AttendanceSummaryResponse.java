package com.integritylabs.attendsecure.dto;

public class AttendanceSummaryResponse {

    private Long studentId;

    private Integer totalClasses;

    private Integer presentClasses;

    private Integer absentClasses;

    private Double attendancePercentage;

    private Double trustScore;

    private String riskLevel;


    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public Integer getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(Integer totalClasses) {
        this.totalClasses = totalClasses;
    }


    public Integer getPresentClasses() {
        return presentClasses;
    }

    public void setPresentClasses(Integer presentClasses) {
        this.presentClasses = presentClasses;
    }


    public Integer getAbsentClasses() {
        return absentClasses;
    }

    public void setAbsentClasses(Integer absentClasses) {
        this.absentClasses = absentClasses;
    }


    public Double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(Double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }


    public Double getTrustScore() {
        return trustScore;
    }

    public void setTrustScore(Double trustScore) {
        this.trustScore = trustScore;
    }


    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
}