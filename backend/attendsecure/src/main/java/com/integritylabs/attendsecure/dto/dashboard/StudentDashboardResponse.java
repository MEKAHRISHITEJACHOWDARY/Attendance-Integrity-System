package com.integritylabs.attendsecure.dto.dashboard;

public class StudentDashboardResponse {

    private Long studentId;

    private String studentName;

    private String department;

    private Integer year;

    private String section;

    private Long totalClasses;

    private Long presentClasses;

    private Long absentClasses;

    private Double attendancePercentage;

    private Double trustScore;

    public StudentDashboardResponse() {
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public Long getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(Long totalClasses) {
        this.totalClasses = totalClasses;
    }

    public Long getPresentClasses() {
        return presentClasses;
    }

    public void setPresentClasses(Long presentClasses) {
        this.presentClasses = presentClasses;
    }

    public Long getAbsentClasses() {
        return absentClasses;
    }

    public void setAbsentClasses(Long absentClasses) {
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
}