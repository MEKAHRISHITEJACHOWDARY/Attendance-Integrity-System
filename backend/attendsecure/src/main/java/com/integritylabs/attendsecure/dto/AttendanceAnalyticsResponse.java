package com.integritylabs.attendsecure.dto;

public class AttendanceAnalyticsResponse {

    private Long subjectId;
    private String subjectName;

    private Integer totalStudents;
    private Integer presentStudents;
    private Integer absentStudents;

    private Double attendancePercentage;


    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }


    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }


    public Integer getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Integer totalStudents) {
        this.totalStudents = totalStudents;
    }


    public Integer getPresentStudents() {
        return presentStudents;
    }

    public void setPresentStudents(Integer presentStudents) {
        this.presentStudents = presentStudents;
    }


    public Integer getAbsentStudents() {
        return absentStudents;
    }

    public void setAbsentStudents(Integer absentStudents) {
        this.absentStudents = absentStudents;
    }


    public Double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(Double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }
}