package com.integritylabs.attendsecure.dto.analytics;

public class OverallAnalyticsResponse {

    private Long totalStudents;

    private Long totalFaculty;

    private Long totalSubjects;

    private Long totalAttendanceRecords;

    private Double overallAttendancePercentage;

    private Double averageTrustScore;

    private Long todayAttendance;

    public OverallAnalyticsResponse() {
    }

    public Long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Long getTotalFaculty() {
        return totalFaculty;
    }

    public void setTotalFaculty(Long totalFaculty) {
        this.totalFaculty = totalFaculty;
    }

    public Long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(Long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public Long getTotalAttendanceRecords() {
        return totalAttendanceRecords;
    }

    public void setTotalAttendanceRecords(Long totalAttendanceRecords) {
        this.totalAttendanceRecords = totalAttendanceRecords;
    }

    public Double getOverallAttendancePercentage() {
        return overallAttendancePercentage;
    }

    public void setOverallAttendancePercentage(Double overallAttendancePercentage) {
        this.overallAttendancePercentage = overallAttendancePercentage;
    }

    public Double getAverageTrustScore() {
        return averageTrustScore;
    }

    public void setAverageTrustScore(Double averageTrustScore) {
        this.averageTrustScore = averageTrustScore;
    }

    public Long getTodayAttendance() {
        return todayAttendance;
    }

    public void setTodayAttendance(Long todayAttendance) {
        this.todayAttendance = todayAttendance;
    }
}