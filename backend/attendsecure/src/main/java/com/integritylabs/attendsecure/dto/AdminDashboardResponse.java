package com.integritylabs.attendsecure.dto;

public class AdminDashboardResponse {

    private long totalStudents;
    private long totalFaculty;
    private long totalSubjects;
    private long totalAttendanceRecords;
    private long todayAttendance;
    private double averageTrustScore;
    private long activeQrSessions;
    private long attendanceVerificationRecords;


    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }


    public long getTotalFaculty() {
        return totalFaculty;
    }

    public void setTotalFaculty(long totalFaculty) {
        this.totalFaculty = totalFaculty;
    }


    public long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }


    public long getTotalAttendanceRecords() {
        return totalAttendanceRecords;
    }

    public void setTotalAttendanceRecords(long totalAttendanceRecords) {
        this.totalAttendanceRecords = totalAttendanceRecords;
    }


    public long getTodayAttendance() {
        return todayAttendance;
    }

    public void setTodayAttendance(long todayAttendance) {
        this.todayAttendance = todayAttendance;
    }


    public double getAverageTrustScore() {
        return averageTrustScore;
    }

    public void setAverageTrustScore(double averageTrustScore) {
        this.averageTrustScore = averageTrustScore;
    }


    public long getActiveQrSessions() {
        return activeQrSessions;
    }

    public void setActiveQrSessions(long activeQrSessions) {
        this.activeQrSessions = activeQrSessions;
    }


    public long getAttendanceVerificationRecords() {
        return attendanceVerificationRecords;
    }

    public void setAttendanceVerificationRecords(long attendanceVerificationRecords) {
        this.attendanceVerificationRecords = attendanceVerificationRecords;
    }

}