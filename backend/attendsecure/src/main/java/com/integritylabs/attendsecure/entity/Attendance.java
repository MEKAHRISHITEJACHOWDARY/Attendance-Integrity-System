package com.integritylabs.attendsecure.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.integritylabs.attendsecure.enums.AttendanceStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
@JoinColumn(name = "subject_id", nullable = false)
private Subject subject;

@ManyToOne
@JoinColumn(name = "faculty_id", nullable = false)
private Faculty faculty;

@Column(nullable = false)
private LocalDate attendanceDate;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private AttendanceStatus status;

@Column(nullable = false)
private LocalDateTime markedAt;
private String remarks;

public Long getAttendanceId() {
    return attendanceId;
}

public void setAttendanceId(Long attendanceId) {
    this.attendanceId = attendanceId;
}


public Student getStudent() {
    return student;
}

public void setStudent(Student student) {
    this.student = student;
}


public Subject getSubject() {
    return subject;
}

public void setSubject(Subject subject) {
    this.subject = subject;
}

public Faculty getFaculty() {
    return faculty;
}

public void setFaculty(Faculty faculty) {
    this.faculty = faculty;
}

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public LocalDateTime getMarkedAt() {
        return markedAt;
    }

    public void setMarkedAt(LocalDateTime markedAt) {
        this.markedAt = markedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

}