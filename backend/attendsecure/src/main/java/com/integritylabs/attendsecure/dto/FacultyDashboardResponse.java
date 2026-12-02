package com.integritylabs.attendsecure.dto;

public class FacultyDashboardResponse {

    private Long facultyId;
    private String facultyName;
    private Integer totalSubjects;
    private Integer totalAttendanceMarked;
    private Integer todayAttendanceMarked;
    private Double averageAttendancePercentage;

    public Long getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public Integer getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(Integer totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public Integer getTotalAttendanceMarked() {
        return totalAttendanceMarked;
    }

    public void setTotalAttendanceMarked(Integer totalAttendanceMarked) {
        this.totalAttendanceMarked = totalAttendanceMarked;
    }

    public Integer getTodayAttendanceMarked() {
        return todayAttendanceMarked;
    }

    public void setTodayAttendanceMarked(Integer todayAttendanceMarked) {
        this.todayAttendanceMarked = todayAttendanceMarked;
    }

    public Double getAverageAttendancePercentage() {
        return averageAttendancePercentage;
    }

    public void setAverageAttendancePercentage(Double averageAttendancePercentage) {
        this.averageAttendancePercentage = averageAttendancePercentage;
    }
}