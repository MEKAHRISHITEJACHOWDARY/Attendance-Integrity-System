package com.integritylabs.attendsecure.dto.analytics;

public class FacultyAnalyticsResponse {

    private Long facultyId;
    private String facultyName;
    private String department;

    private Long classesConducted;
    private Long todayClasses;
    private Long subjectsHandled;
    private Long totalStudentsMarked;

    public FacultyAnalyticsResponse() {
    }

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getClassesConducted() {
        return classesConducted;
    }

    public void setClassesConducted(Long classesConducted) {
        this.classesConducted = classesConducted;
    }

    public Long getTodayClasses() {
        return todayClasses;
    }

    public void setTodayClasses(Long todayClasses) {
        this.todayClasses = todayClasses;
    }

    public Long getSubjectsHandled() {
        return subjectsHandled;
    }

    public void setSubjectsHandled(Long subjectsHandled) {
        this.subjectsHandled = subjectsHandled;
    }

    public Long getTotalStudentsMarked() {
        return totalStudentsMarked;
    }

    public void setTotalStudentsMarked(Long totalStudentsMarked) {
        this.totalStudentsMarked = totalStudentsMarked;
    }
}